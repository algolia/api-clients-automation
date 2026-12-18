import { afterEach, beforeEach, describe, expect, test, vi } from 'vitest';

import { createBrowserLocalStorageCache, createFallbackableCache, createMemoryCache } from '../../cache';
import { createNullLogger } from '../../logger';
import {
  createHostState,
  createStatefulHost,
  createStatelessHost,
  createTransporter,
  isStatefulHostTimedOut,
  isStatefulHostUp,
} from '../../transporter';
import type { AlgoliaAgent, Cache, EndRequest, Host, Response } from '../../types';

const algoliaAgent: AlgoliaAgent = {
  value: 'test',
  add: () => algoliaAgent,
};

// Keys in a different order than `createStatelessHost`, with a port, as users can pass them.
const hostA: Host = { port: 8080, protocol: 'http', accept: 'readWrite', url: 'host-a.example' };
const hostB: Host = { url: 'host-b.example', accept: 'readWrite', protocol: 'http' };

const ok: Response = { status: 200, content: '{}', isTimedOut: false };
const timedOut: Response = { status: 0, content: '', isTimedOut: true };
const serverError: Response = { status: 500, content: '{"message":"error"}', isTimedOut: false };

const request = { method: 'GET' as const, path: '/1/test', queryParameters: {}, headers: {} };

function makeTransporter(hostsCache: Cache, send: (url: string) => Response) {
  const requests: EndRequest[] = [];
  const transporter = createTransporter({
    hosts: [hostA, hostB],
    hostsCache,
    baseHeaders: {},
    baseQueryParameters: {},
    algoliaAgent,
    logger: createNullLogger(),
    timeouts: { connect: 1000, read: 2000, write: 3000 },
    requester: {
      send: async (endRequest) => {
        requests.push(endRequest);
        return send(endRequest.url);
      },
    },
    requestsCache: createMemoryCache({ serializable: false }),
    responsesCache: createMemoryCache(),
  });
  const calls = (url: string): number => requests.filter((r) => r.url.includes(url)).length;

  return { transporter, requests, calls };
}

const caches: Array<[string, () => Cache, boolean, string | undefined]> = [
  ['memory cache', () => createMemoryCache(), false, undefined],
  [
    'browser local storage cache',
    () =>
      createFallbackableCache({
        caches: [createBrowserLocalStorageCache({ key: 'hosts-cache-test' }), createMemoryCache()],
      }),
    typeof window === 'undefined',
    'algolia-client-js-hosts-cache-test',
  ],
];

describe.each(caches)('transporter hosts cache with a %s', (_, createCache, skip, localStorageKey) => {
  beforeEach(() => {
    if (typeof window !== 'undefined') {
      window.localStorage.clear();
    }
  });

  afterEach(() => {
    vi.useRealTimers();
  });

  test.skipIf(skip)('does not retry a timed out host first on the next requests', async () => {
    const { transporter, requests, calls } = makeTransporter(createCache(), (url) =>
      url.includes('host-a.example') ? timedOut : ok,
    );

    await transporter.request(request);
    await transporter.request(request);
    await transporter.request(request);

    expect(calls('host-a.example')).toBe(1);
    expect(calls('host-b.example')).toBe(3);
    // Once a host timed out, the next requests use a higher timeout, as in v4.
    expect(requests[2].connectTimeout).toBe(4000);
  });

  test.skipIf(skip)('does not retry a down host on the next requests', async () => {
    const { transporter, calls } = makeTransporter(createCache(), (url) =>
      url.includes('host-a.example') ? serverError : ok,
    );

    await transporter.request(request);
    await transporter.request(request);

    expect(calls('host-a.example')).toBe(1);
    expect(calls('host-b.example')).toBe(2);
  });

  test.skipIf(skip)('retries a timed out host after the other hosts', async () => {
    let hostBUp = true;
    const { transporter, requests } = makeTransporter(createCache(), (url) => {
      if (url.includes('host-a.example')) {
        return hostBUp ? timedOut : ok;
      }
      return hostBUp ? ok : serverError;
    });

    await transporter.request(request);
    hostBUp = false;
    await transporter.request(request);

    expect(requests.map((r) => new URL(r.url).host)).toEqual([
      'host-a.example:8080',
      'host-b.example',
      'host-b.example',
      'host-a.example:8080',
    ]);
  });

  test.skipIf(skip)('retries the host once its state expired', async () => {
    vi.useFakeTimers({ toFake: ['Date'] });
    const { transporter, calls } = makeTransporter(createCache(), (url) =>
      url.includes('host-a.example') ? timedOut : ok,
    );

    await transporter.request(request);
    vi.setSystemTime(Date.now() + 2 * 60 * 1000 + 1);
    await transporter.request(request);

    expect(calls('host-a.example')).toBe(2);
  });

  test.skipIf(skip || localStorageKey === undefined)('keeps one local storage entry per host', async () => {
    const { transporter } = makeTransporter(createCache(), () => serverError);

    for (let i = 0; i < 3; i++) {
      await expect(transporter.request(request)).rejects.toMatchObject({ name: 'RetryError' });
    }

    const namespace = JSON.parse(window.localStorage.getItem(localStorageKey ?? '') || '{}');
    expect(Object.keys(namespace)).toEqual([
      JSON.stringify(createStatelessHost(hostA)),
      JSON.stringify(createStatelessHost(hostB)),
    ]);
  });
});

describe('host state', () => {
  afterEach(() => {
    vi.useRealTimers();
  });

  test('is plain data that survives serialization', () => {
    const state = JSON.parse(JSON.stringify(createHostState(hostA, 'timed out')));

    expect(state).toEqual({ ...createStatelessHost(hostA), status: 'timed out', lastUpdate: expect.any(Number) });
    expect(isStatefulHostUp(state)).toBe(false);
    expect(isStatefulHostTimedOut(state)).toBe(true);
  });

  test('expires after 2 minutes', () => {
    vi.useFakeTimers({ toFake: ['Date'] });
    const state = createHostState(hostA, 'down');

    vi.setSystemTime(Date.now() + 2 * 60 * 1000 + 1);

    expect(isStatefulHostUp(state)).toBe(true);
    expect(isStatefulHostTimedOut(state)).toBe(false);
  });

  test('the deprecated createStatefulHost still exposes isUp and isTimedOut', () => {
    const host = createStatefulHost(hostA, 'timed out');

    expect(host).toMatchObject({ ...hostA, status: 'timed out' });
    expect(host.isUp()).toBe(false);
    expect(host.isTimedOut()).toBe(true);
  });
});

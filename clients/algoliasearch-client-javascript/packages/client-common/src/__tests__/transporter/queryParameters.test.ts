import { describe, expect, test, vi } from 'vitest';
import { createNullCache } from '../../cache';
import { createNullLogger } from '../../logger';
import { createTransporter, serializeQueryParameters } from '../../transporter';
import type { AlgoliaAgent, EndRequest, Requester } from '../../types';

function makeTransporter(onSend: (req: EndRequest) => void) {
  const algoliaAgent: AlgoliaAgent = {
    value: 'test',
    add: () => algoliaAgent,
  };
  const requester: Requester = {
    send: vi.fn(async (req: EndRequest) => {
      onSend(req);
      return { status: 200, content: '{}', isTimedOut: false };
    }),
    sendStream: vi.fn(async (req: EndRequest) => {
      onSend(req);
      return new ReadableStream<Uint8Array>({
        start(controller) {
          controller.close();
        },
      });
    }),
  };

  return createTransporter({
    hosts: [{ url: 'example.com', accept: 'readWrite', protocol: 'https' }],
    hostsCache: createNullCache(),
    requestsCache: createNullCache(),
    responsesCache: createNullCache(),
    logger: createNullLogger(),
    algoliaAgent,
    baseHeaders: {},
    baseQueryParameters: {},
    timeouts: { connect: 1000, read: 2000, write: 3000 },
    requester,
  });
}

describe('serializeQueryParameters', () => {
  test('serializes plain object values as JSON instead of [object Object]', () => {
    expect(serializeQueryParameters({ filter: { a: 1, b: 'x' } })).toBe(
      `filter=${encodeURIComponent(JSON.stringify({ a: 1, b: 'x' }))}`,
    );
  });

  test('serializes empty object values as {}', () => {
    expect(serializeQueryParameters({ empty: {} })).toBe('empty=%7B%7D');
  });

  test('serializes null-prototype plain objects as JSON', () => {
    const nullProto = Object.assign(Object.create(null), { a: 1 });
    expect(serializeQueryParameters({ filter: nullProto })).toBe(
      `filter=${encodeURIComponent(JSON.stringify({ a: 1 }))}`,
    );
  });

  test('preserves custom toString() on class instances', () => {
    class CustomParam {
      constructor(private readonly raw: string) {}
      toString() {
        return this.raw;
      }
    }

    expect(serializeQueryParameters({ custom: new CustomParam('custom value') })).toBe('custom=custom%20value');
  });

  test('preserves array, primitive, null, and undefined handling', () => {
    expect(
      serializeQueryParameters({
        arr: ['a', 'b'],
        bool: false,
        emptyStr: '',
        nil: null,
        num: 0,
        omitted: undefined,
        str: 'hello world',
      }),
    ).toBe('arr=a%2Cb&bool=false&emptyStr=&nil=null&num=0&str=hello%20world');
  });

  test('returns empty string for empty parameters', () => {
    expect(serializeQueryParameters({})).toBe('');
  });
});

describe('createTransporter queryParameters serialization', () => {
  test('serializes object values in requestOptions.queryParameters on request()', async () => {
    let sentUrl = '';
    const transporter = makeTransporter((req) => {
      sentUrl = req.url;
    });

    await transporter.request(
      { method: 'GET', path: '/1/test', queryParameters: {}, headers: {} },
      { queryParameters: { custom: { foo: 'bar' } } },
    );

    expect(sentUrl).toContain(`custom=${encodeURIComponent(JSON.stringify({ foo: 'bar' }))}`);
    expect(sentUrl).not.toContain('%5Bobject%20Object%5D');
  });

  test('serializes object values in requestOptions.queryParameters on requestStream()', async () => {
    let sentUrl = '';
    const transporter = makeTransporter((req) => {
      sentUrl = req.url;
    });

    for await (const _event of transporter.requestStream(
      { method: 'POST', path: '/1/stream', queryParameters: {}, headers: {} },
      { queryParameters: { custom: { foo: 'bar' } } },
    )) {
      // empty stream
    }

    expect(sentUrl).toContain(`custom=${encodeURIComponent(JSON.stringify({ foo: 'bar' }))}`);
    expect(sentUrl).not.toContain('%5Bobject%20Object%5D');
  });
});

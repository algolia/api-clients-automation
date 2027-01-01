import { describe, expect, it } from 'vitest';

import { stackFrameWithoutCredentials, stackTraceWithoutCredentials } from '../../transporter/stackTrace';
import type { StackFrame } from '../../types';

function makeStackFrame(headers: Record<string, string>): StackFrame {
  return {
    host: { protocol: 'https', url: 'app-dsn.algolia.net', accept: 'readWrite' },
    request: {
      connectTimeout: 2000,
      headers,
      method: 'POST',
      responseTimeout: 5000,
      url: 'https://app-dsn.algolia.net/1/indexes/test/query',
    },
    response: { content: '{}', isTimedOut: false, status: 500 },
    triesLeft: 0,
  };
}

describe('stackFrameWithoutCredentials', () => {
  it('redacts lowercase x-algolia-api-key without mutating input', () => {
    const frame = makeStackFrame({ 'x-algolia-api-key': 'secret', 'x-algolia-application-id': 'APP_ID' });

    const redacted = stackFrameWithoutCredentials(frame);

    expect(redacted.request.headers).toEqual({
      'x-algolia-api-key': '*****',
      'x-algolia-application-id': 'APP_ID',
    });
    expect(frame.request.headers['x-algolia-api-key']).toBe('secret');
  });

  it('redacts x-algolia-api-key regardless of header casing', () => {
    const frame = makeStackFrame({
      'X-Algolia-API-Key': 'secret-mixed',
      'X-ALGOLIA-API-KEY': 'secret-upper',
      'x-algolia-application-id': 'APP_ID',
    });

    const redacted = stackFrameWithoutCredentials(frame);

    expect(redacted.request.headers).toEqual({
      'X-Algolia-API-Key': '*****',
      'X-ALGOLIA-API-KEY': '*****',
      'x-algolia-application-id': 'APP_ID',
    });
  });

  it('leaves headers unchanged when no api key header is present or value is empty', () => {
    const empty = makeStackFrame({ 'X-Algolia-API-Key': '', 'x-algolia-application-id': 'APP_ID' });
    expect(stackFrameWithoutCredentials(empty).request.headers).toEqual({
      'X-Algolia-API-Key': '',
      'x-algolia-application-id': 'APP_ID',
    });

    const missing = makeStackFrame({ 'x-algolia-application-id': 'APP_ID' });
    expect(stackFrameWithoutCredentials(missing).request.headers).toEqual({
      'x-algolia-application-id': 'APP_ID',
    });
  });
});

describe('stackTraceWithoutCredentials', () => {
  it('redacts credentials across all stack frames', () => {
    const trace = [
      makeStackFrame({ 'x-algolia-api-key': 'secret-1' }),
      makeStackFrame({ 'X-Algolia-Api-Key': 'secret-2' }),
    ];

    const redacted = stackTraceWithoutCredentials(trace);

    expect(redacted[0].request.headers['x-algolia-api-key']).toBe('*****');
    expect(redacted[1].request.headers['X-Algolia-Api-Key']).toBe('*****');
  });
});

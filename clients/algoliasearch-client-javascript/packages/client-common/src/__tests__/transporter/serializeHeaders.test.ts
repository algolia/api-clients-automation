import { describe, expect, test } from 'vitest';
import { serializeHeaders } from '../../transporter/helpers';

describe('serializeHeaders', () => {
  test('defaults accept header to application/json and lowercases all keys', () => {
    expect(serializeHeaders({ 'X-Base': '1' }, { 'X-Request': '2' }, { 'X-Option': '3' })).toEqual({
      accept: 'application/json',
      'x-base': '1',
      'x-request': '2',
      'x-option': '3',
    });
  });

  test('preserves precedence regardless of header casing', () => {
    expect(
      serializeHeaders(
        { 'x-algolia-api-key': 'base-key' },
        { 'X-Algolia-API-Key': 'request-key' },
        { 'x-algolia-api-key': 'override-key' },
      ),
    ).toEqual({
      accept: 'application/json',
      'x-algolia-api-key': 'override-key',
    });
  });

  test('lets requestOptions Accept override lowercase baseHeaders accept', () => {
    expect(serializeHeaders({ accept: 'text/plain' }, {}, { Accept: 'application/xml' })).toEqual({
      accept: 'application/xml',
    });
  });
});

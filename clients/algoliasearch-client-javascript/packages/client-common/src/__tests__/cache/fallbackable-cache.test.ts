import { describe, expect, test, vi } from 'vitest';

import {
  createBrowserLocalStorageCache,
  createFallbackableCache,
  createMemoryCache,
  createNullCache,
} from '../../cache';

const version = 'foobar';
const notAvailableStorage = new Proxy(window.localStorage, {
  get() {
    return (): void => {
      throw new Error('Component is not available');
    };
  },
});

type DefaultValue = Promise<Record<number, number>>;

describe('fallbackable cache', () => {
  const key = { 1: 2 };
  const value = { 3: 4 };
  const defaultValue = (): DefaultValue => Promise.resolve({ 5: 6 });

  test('always fallback in null cache', async () => {
    const cache = createFallbackableCache({ caches: [] });

    await cache.set(key, value);
    expect(await cache.get(key, defaultValue)).toEqual({
      5: 6,
    });
  });

  describe('order', () => {
    test('use memory cache', async () => {
      const cache = createFallbackableCache({
        caches: [createMemoryCache()],
      });

      await cache.set(key, value);

      expect(await cache.get(key, defaultValue)).toEqual({
        3: 4,
      });
    });

    test('use null cache first', async () => {
      const cache = createFallbackableCache({
        caches: [createNullCache(), createMemoryCache()],
      });

      await cache.set(key, value);

      expect(await cache.get(key, defaultValue)).toEqual({
        5: 6,
      });
    });
  });

  test('fallback to to memory cache', async () => {
    const cache = createFallbackableCache({
      caches: [
        createBrowserLocalStorageCache({
          key: version,
          // @ts-expect-error this will make the cache fail, and normally we fallback on memory cache
          localStorage: {},
        }),
        createMemoryCache(),
      ],
    });

    await cache.set(key, value);

    expect(await cache.get(key, defaultValue)).toEqual({
      3: 4,
    });
  });

  test('fallback to null cache', async () => {
    const cache = createFallbackableCache({
      caches: [
        createBrowserLocalStorageCache({
          key: version,
          // @ts-expect-error this will make the cache fail, and normally we fallback on memory cache
          localStorage: {},
        }),
      ],
    });

    await cache.set(key, value);

    expect(await cache.get(key, defaultValue)).toEqual({
      5: 6,
    });
  });

  test('fallback to memory cache', async () => {
    const cache = createFallbackableCache({
      caches: [
        createBrowserLocalStorageCache({
          key: version,
          // @ts-expect-error this will make the cache fail
          localStorage: {},
        }),
        createBrowserLocalStorageCache({
          key: version,
          localStorage: notAvailableStorage, // this will make the cache fail due localStorage not available
        }),
        createMemoryCache(),
      ],
    });

    await cache.set(key, value);

    expect(await cache.get(key, defaultValue)).toEqual({
      3: 4,
    });

    await cache.clear();

    expect(await cache.get(key, defaultValue)).toEqual({
      5: 6,
    });
  });

  test('does not fall back or re-run defaultValue when defaultValue rejects', async () => {
    const error = new Error('request failed');
    const failingDefaultValue = vi.fn(() => Promise.reject(error));
    const fallbackCache = createMemoryCache();
    const fallbackGet = vi.spyOn(fallbackCache, 'get');

    const cache = createFallbackableCache({
      caches: [createMemoryCache(), fallbackCache],
    });

    await expect(cache.get(key, failingDefaultValue)).rejects.toBe(error);
    expect(failingDefaultValue).toHaveBeenCalledTimes(1);
    expect(fallbackGet).not.toHaveBeenCalled();
  });

  test('falls back on cache error but stops once defaultValue rejects', async () => {
    const error = new Error('request failed');
    const failingDefaultValue = vi.fn(() => Promise.reject(error));
    const thirdCache = createMemoryCache();
    const thirdGet = vi.spyOn(thirdCache, 'get');

    const cache = createFallbackableCache({
      caches: [
        createBrowserLocalStorageCache({
          key: version,
          localStorage: notAvailableStorage,
        }),
        createMemoryCache(),
        thirdCache,
      ],
    });

    await expect(cache.get(key, failingDefaultValue)).rejects.toBe(error);
    expect(failingDefaultValue).toHaveBeenCalledTimes(1);
    expect(thirdGet).not.toHaveBeenCalled();
  });
});

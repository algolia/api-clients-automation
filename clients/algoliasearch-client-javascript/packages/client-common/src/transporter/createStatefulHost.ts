import type { Host, HostState, StatefulHost } from '../types';

// By default, API Clients at Algolia have expiration delay of 5 mins.
// In the JavaScript client, we have 2 mins.
const EXPIRATION_DELAY = 2 * 60 * 1000;

/**
 * Returns the host without its state, with a fixed key order, so it can be used
 * as a stable `hostsCache` key and sent to the requester.
 */
export function createStatelessHost({ url, accept, protocol, port }: Host): Host {
  return port === undefined ? { url, accept, protocol } : { url, accept, protocol, port };
}

/**
 * Returns the state of the host as plain data, so it survives the serialization of the `hostsCache`.
 */
export function createHostState(host: Host, status: HostState['status'] = 'up'): HostState {
  return { ...createStatelessHost(host), status, lastUpdate: Date.now() };
}

export function isStatefulHostUp(host: Pick<HostState, 'status' | 'lastUpdate'>): boolean {
  return host.status === 'up' || Date.now() - host.lastUpdate > EXPIRATION_DELAY;
}

export function isStatefulHostTimedOut(host: Pick<HostState, 'status' | 'lastUpdate'>): boolean {
  return host.status === 'timed out' && Date.now() - host.lastUpdate <= EXPIRATION_DELAY;
}

/**
 * @deprecated Use `createHostState` with `isStatefulHostUp` and `isStatefulHostTimedOut` instead: the `isUp` and `isTimedOut` methods are lost when the host is serialized by the `hostsCache`.
 */
export function createStatefulHost(host: Host, status: StatefulHost['status'] = 'up'): StatefulHost {
  const state: HostState = { ...host, status, lastUpdate: Date.now() };

  return {
    ...state,
    isUp: () => isStatefulHostUp(state),
    isTimedOut: () => isStatefulHostTimedOut(state),
  };
}

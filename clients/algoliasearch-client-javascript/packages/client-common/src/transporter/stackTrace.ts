import type { Headers, StackFrame } from '../types';

export function stackTraceWithoutCredentials(stackTrace: StackFrame[]): StackFrame[] {
  return stackTrace.map((stackFrame) => stackFrameWithoutCredentials(stackFrame));
}

export function stackFrameWithoutCredentials(stackFrame: StackFrame): StackFrame {
  const modifiedHeaders: Headers = {};

  for (const key of Object.keys(stackFrame.request.headers)) {
    if (key.toLowerCase() === 'x-algolia-api-key' && stackFrame.request.headers[key]) {
      modifiedHeaders[key] = '*****';
    }
  }

  return {
    ...stackFrame,
    request: {
      ...stackFrame.request,
      headers: {
        ...stackFrame.request.headers,
        ...modifiedHeaders,
      },
    },
  };
}

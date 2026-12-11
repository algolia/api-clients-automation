# version must stay in sync with config/.swift-ci-version, CI checks the drift
FROM ghcr.io/nicklockwood/swiftformat:0.64.8@sha256:92c0604a382324aa0df61abb3fbc006cc629c6da85580ae9eb5f1fe883cac3b8 AS swift_format
FROM swift:6.4.3-jammy@sha256:a76121ceda0315af40b7c15e71a8447248a318787b0d8b41b212a2812279542f

COPY --from=swift_format /usr/bin/swiftformat /usr/bin/swiftformat

# Global dependencies
RUN apt-get update \
  && apt-get install -y --no-install-recommends zlib1g-dev \
  && apt-get clean \
  && rm -rf /var/lib/apt/lists/*

WORKDIR /app

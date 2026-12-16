#!/bin/sh
set -eu

case "${1:-}" in
  build|start) ;;
  *) echo "usage: $0 build|start" >&2; exit 2 ;;
esac

exporter_commit="${EXPORTER_COMMIT:-6e461cf066edf2491453a7edffcce51942f09f9b}"
exporter_module="github.com/MateuxLucax/timemore-dot-prometheus-exporter"
cache_root="${XDG_CACHE_HOME:-$HOME/.cache}/catucai-exporter"
build_bin="$cache_root/$exporter_commit/exporter"

build() {
  mkdir -p "$cache_root/$exporter_commit"
  if [ -x "$build_bin" ]; then return 0; fi
  tmp="$build_bin.tmp.$$"
  rm -f "$tmp"
  GOBIN="$(dirname "$tmp")" CGO_ENABLED=0 go install "$exporter_module@$exporter_commit"
  mv "$cache_root/$exporter_commit/timemore-dot-prometheus-exporter" "$tmp" 2>/dev/null || true
  if [ -x "$tmp" ]; then mv "$tmp" "$build_bin"; else echo "exporter.sh: go install produced no binary at $tmp" >&2; exit 1; fi
}

start() {
  out_dir="${1:?start needs an output directory}"
  port="${EXPORTER_PORT:-8099}"
  build
  mkdir -p "$out_dir"
  AUTH_TOKEN="${AUTH_TOKEN:?start needs AUTH_TOKEN}" \
    LISTEN_ADDR="127.0.0.1:$port" \
    DB_PATH="$out_dir/catucai.db" \
    SYNC_INTERVAL=1h \
    REMOTE_WRITE_URL="http://127.0.0.1:9/api/v1/write" \
    exec "$build_bin" >"$out_dir/server.log" 2>&1
}

"$@"

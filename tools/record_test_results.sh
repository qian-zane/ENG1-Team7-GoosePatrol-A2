#!/usr/bin/env bash
set -euo pipefail

cd "$(git rev-parse --show-toplevel)"

export TEST_COMMIT="$(git rev-parse --short HEAD)"

if [ -n "$(git status --porcelain)" ]; then
    export TEST_DIRTY=true
else
    export TEST_DIRTY=false
fi

python3 tools/record_test_results.py

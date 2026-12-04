#!/usr/bin/env bash
set -euo pipefail

cd "$(git rev-parse --show-toplevel)"

DIR=docs/planning/development-history
mkdir -p "$DIR"

git log a1-baseline..HEAD \
    --reverse \
    --date=iso \
    --pretty=format:'%h | %ad | %an | %s' \
    > "$DIR/git-history.txt"

git diff --stat a1-baseline HEAD \
    > "$DIR/change-summary.txt"

git diff --name-status a1-baseline HEAD \
    > "$DIR/changed-files.txt"

git rev-parse HEAD > "$DIR/source-checkpoint.txt"

echo "Development history updated."

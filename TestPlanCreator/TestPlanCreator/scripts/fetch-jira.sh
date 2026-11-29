#!/usr/bin/env bash

set -euo pipefail

if [[ $# -ne 1 ]]; then
  echo "Usage: $0 <issue-key>" >&2
  exit 1
fi

script_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
env_file="${script_dir}/../.env"

if [[ ! -f "$env_file" ]]; then
  echo "Environment file not found: ${env_file}" >&2
  exit 1
fi

set -a
# shellcheck disable=SC1090
source "$env_file"
set +a

: "${JIRA_API_TOKEN:?JIRA_API_TOKEN is missing from ${env_file}}"
: "${JIRA_EMAIL:?JIRA_EMAIL is missing from ${env_file}}"
: "${JIRA_URL:?JIRA_URL is missing from ${env_file}}"

issue_key="$1"
jira_url="${JIRA_URL%/}"

case "$jira_url" in
  http://*|https://*) ;;
  *)
    echo "JIRA_URL must start with http:// or https:// in ${env_file}" >&2
    exit 1
    ;;
esac

curl --fail-with-body --silent --show-error \
  --user "${JIRA_EMAIL}:${JIRA_API_TOKEN}" \
  --header "Accept: application/json" \
  "${jira_url}/rest/api/3/issue/${issue_key}"

#!/usr/bin/env bash
set -eu

# Check inline Markdown file links, not external URLs or heading fragments.
link=']\(([^)]+)\)'
for doc in README.md CONTRIBUTING.md; do
    while IFS= read -r line || [[ -n $line ]]; do
        while [[ $line =~ $link ]]; do
            target=${BASH_REMATCH[1]}
            line=${line#*"${BASH_REMATCH[0]}"}
            case $target in
                https://*|http://*|mailto:*|\#*) continue ;;
            esac
            if [[ ! -f ${target%%#*} ]]; then
                printf '%s: broken file link: %s\n' "$doc" "$target" >&2
                exit 1
            fi
        done
    done < "$doc"
done

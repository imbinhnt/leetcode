#!/usr/bin/env bash
set -eu
set -o noclobber

if [[ $# -ne 3 || ! $1 =~ ^0*[1-9][0-9]*$ ||
      ! $2 =~ ^[a-z0-9]+(-[a-z0-9]+)*$ || ! $3 =~ ^[A-Z][a-zA-Z0-9]*$ ]]; then
    printf 'Usage: %s <positive-number> <problem-slug> <ClassName>\nExample: %s 0015 3sum ThreeSum\n' "$0" "$0" >&2
    exit 2
fi

if [[ ! -d src/main/java || ! -d src/test/java ]]; then
    printf 'Run this script from the repository root.\n' >&2
    exit 1
fi

printf -v number '%04d' "$((10#$1))"
slug=$2
class=$3
solution="src/main/java/$class.java"
test="src/test/java/${class}Test.java"

for file in "$solution" "$test"; do
    if [[ -e $file || -L $file ]]; then
        printf 'Refusing to overwrite %s\n' "$file" >&2
        exit 1
    fi
done

printf '%s\n' "// LeetCode $number | https://leetcode.com/problems/$slug/
// Difficulty:
// Pattern:
// Time:
// Space:

public class $class {
}" > "$solution"

printf '%s\n' "import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.fail;

class ${class}Test {
    @Test
    void examples() {
        fail(\"Replace this placeholder with the problem examples.\");
    }
}" > "$test"

printf 'Created %s and %s\n' "$solution" "$test"
printf '%s\n' '1. Replace the failing placeholder with tests, then implement the solution.' \
    '2. Run mvn -B verify and submit to LeetCode.' \
    '3. Update README.md, schedule a review and run ./scripts/check-links.sh.' \
    '4. Open a pull request only after LeetCode returns Accepted.'

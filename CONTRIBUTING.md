# Contributing

Use Java 21 and Maven. Work on one problem per branch.

## Solve and test

1. Switch to `main` and run `git pull --ff-only`. Create a branch from the updated `main` named `solve/<problem-number>-<problem-name>` (e.g. `solve/0001-two-sum`). Never commit directly to `main`.
2. Add the solution in `src/main/java` and a matching JUnit 5 test in `src/test/java` (e.g. `TwoSum.java` and `TwoSumTest.java`).
3. Cover all problem examples and add your own edge cases. When feasible, compare the solution against a brute-force implementation on small random inputs.
4. Run `mvn -B verify` from the repository root. Once the tests pass, submit the solution to LeetCode. Local tests do not replace LeetCode's hidden tests.

## Open and merge a pull request

1. Update the [Progress](README.md#progress) counts and add a row to the [Solutions](README.md#solutions) table.
2. Write commit messages in English using Conventional Commits, e.g. `feat: solve Two Sum`.
3. Open a pull request only after LeetCode returns **Accepted**.
4. Merge only when GitHub Actions CI passes. Delete the branch after merging.

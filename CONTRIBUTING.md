# Contributing

Use Java 21, Maven and Bash. Run commands from the repository root.

## Daily practice

1. Switch to `main` and run `git pull --ff-only`. Create one branch per problem from the updated `main`: `solve/<number>-<slug>` (e.g. `solve/0001-two-sum`). Never commit directly to `main`.
2. Run `./scripts/new-problem.sh 0015 3sum ThreeSum` for 3Sum. Substitute the four-digit ID, LeetCode slug and Java class name for your problem. The script creates `src/main/java/ThreeSum.java` and `src/test/java/ThreeSumTest.java` without overwriting files or changing Git.
3. Write JUnit 5 tests before or alongside the solution. Replace the failing placeholder with the problem examples, add your own edge cases and, when feasible, compare small random inputs against brute force with a fixed seed.
4. Implement the solution and fill in its header. Run `mvn -B verify`. Once it passes, submit to LeetCode. Local tests do not replace LeetCode's hidden tests.

## Before opening a pull request

1. Add a [Solutions](README.md#solutions) row with the Java link, complexity and a one-line **Approach**. Update [Progress](README.md#progress) by difficulty and link the test under one primary pattern.
2. Copy the [note template](docs/templates/problem-note.md) to `docs/<number>-<slug>.md`. Explain the key decision and set a review date.
3. Run `./scripts/check-links.sh` to check local file links in both guides, then `mvn -B verify`. Fix any failures before opening a PR.
4. Use Conventional Commits in English, e.g. `feat: solve 3Sum`. Open a PR only after LeetCode returns **Accepted**. Merge only when GitHub Actions CI passes, then delete the branch.

## Weekly review

Re-solve due problems without looking at the code. Record what you missed in the [review log](docs/review-log.md) and set the next review date in each note.

# AGENTS.md

Guidelines for AI agents and contributors working on this repository.

## Project Overview

This is a Java 17 Maven project containing LeetCode problem solutions with JUnit 5 unit tests.

## Build & Test

```bash
# Compile the project
mvn compile

# Run all tests
mvn test

# Full build (compile + test + package)
mvn package
```

## Project Structure

```
src/
  main/java/          # Solution classes
  test/java/          # JUnit 5 tests (mirror the main source structure)
pom.xml               # Maven project configuration
```

## Clean Code Guidelines

### Naming Conventions

- **Classes**: Use `PascalCase`. Name should clearly describe the problem or algorithm (e.g., `LongestSubstring`, `TwoSum`).
- **Methods**: Use `camelCase`. Name should describe what the method does (e.g., `getLongestSubString`, `isIPv4Address`).
- **Variables**: Use `camelCase`. Prefer descriptive names over single letters (e.g., `startPointer` over `sp`).
- **Constants**: Use `UPPER_SNAKE_CASE`.
- **Test classes**: Name as `<ClassName>Test.java` and place in the matching package under `src/test/java/`.

### Code Organization

- Place each solution in its own class file.
- Group related problems into packages when appropriate (e.g., `com.job.interviews`).
- Keep `main` methods minimal — they are only for quick local testing. Prefer JUnit tests for validation.
- Each solution class should have a corresponding test class.

### Code Style

- Use 4-space indentation (tabs converted to spaces).
- Keep methods short and focused — one method should solve one sub-problem.
- Remove unused imports and dead code before committing.
- Avoid commented-out code in final commits.
- Add a brief class-level comment or Javadoc describing the problem being solved and the approach used.

### Documentation

- Each solution class should include:
  - A comment with the problem description or a link to the LeetCode problem.
  - The algorithmic approach (e.g., "Sliding Window", "Dynamic Programming", "Two Pointers").
  - Time and space complexity annotations.

Example:

```java
/**
 * LeetCode #3: Longest Substring Without Repeating Characters
 * Approach: Sliding Window
 * Time Complexity: O(n)
 * Space Complexity: O(min(n, m)) where m is the character set size
 */
```

### Testing

- Write JUnit 5 tests for every solution.
- Cover edge cases: empty input, single element, large input, boundary values.
- Use descriptive test method names (e.g., `testEmptyString`, `testSingleCharacter`).
- Use `@DisplayName` annotations for readability when method names are not self-explanatory.

### Version Control

- Do not commit IDE-specific files (`.idea/`, `.classpath`, `.project`, etc.).
- Do not commit build artifacts (`target/`).
- Write clear, concise commit messages describing what was added or changed.
- One logical change per commit.

### Dependencies

- Do not add unnecessary dependencies. This project intentionally uses only the Java standard library for solutions.
- Only `junit-jupiter` is used for testing — keep it that way unless there is a strong reason to add more.

### What NOT to Do

- Do not use `System.out.println` for testing — write proper JUnit assertions.
- Do not leave `main` methods with hardcoded test cases as the primary means of verification.
- Do not suppress or ignore exceptions silently.
- Do not use wildcard imports (`import java.util.*`).

# Code Review Rules

## Review Types

### Technical Review
Focuses on code quality, structure, and adherence to automation standards.

**Checklist:**
- [ ] Proper naming conventions (PascalCase classes, camelCase methods)
- [ ] No hardcoded waits — uses WaitConstants
- [ ] No hardcoded strings — uses Constants class
- [ ] Proper use of Modified POM (Pages/Functions separation)
- [ ] Screenshots captured at key interaction points
- [ ] Logging at major checkpoints
- [ ] No unused imports, variables, or dead code
- [ ] JavaDoc present on public methods
- [ ] No credentials or sensitive data in code
- [ ] Try-catch used only when necessary with meaningful messages

### Functional Review
Compares script implementation against test case steps.

**Checklist:**
- [ ] All test steps from test case are implemented
- [ ] Assertions match expected results from test case
- [ ] Data used matches test case preconditions
- [ ] Navigation flow matches the documented path
- [ ] Edge cases and negative scenarios covered (if in test case)
- [ ] Proper setup/teardown for test isolation

## Scoring Criteria

| Score | Meaning |
|-------|---------|
| 95-100% | Production-ready, no changes needed |
| 80-94% | Minor issues, quick fixes required |
| 60-79% | Significant gaps, refactoring needed |
| < 60% | Major rewrite required |

## Review Output Format

```
## Technical Review: [Script Name]

### Summary
- Score: XX%
- Issues Found: X
- Critical: X | Major: X | Minor: X

### Findings
| # | Severity | Location | Issue | Recommendation |
|---|----------|----------|-------|----------------|
| 1 | Critical | Line XX  | ...   | ...            |

### Verdict
[PASS / PASS WITH CHANGES / FAIL]
```

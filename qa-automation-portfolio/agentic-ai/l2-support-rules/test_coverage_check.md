# Test Coverage Check Rule

## Trigger
Before closing or resolving any Jira ticket — or when user says "coverage check for [ISSUE]".

## Steps

1. **Query Zephyr for linked test cases** using the issue key

2. **If no test cases linked:**
   - Warn: "⚠️ No test coverage for this issue."
   - Ask if user wants to proceed without coverage or create a test case first

3. **If test cases exist**, check latest execution status:
   - **Pass** → ✅ Covered and verified
   - **Fail** → ⚠️ Retest needed before closing
   - **Not Executed** → ⚠️ Run tests before closing
   - **Blocked** → ⚠️ Resolve blocker before closing

4. **Post coverage summary as Jira comment:**

```
🧪 Test Coverage Check

| Test Case | Last Status | Executed On | Executed By |
|---|---|---|---|
| PROJ-T123 | Pass ✅ | 2026-05-25 | J. Doe |
| PROJ-T456 | Fail ❌ | 2026-05-20 | A. Smith |

Coverage: 1/2 passing

⚠️ Recommendation: Retest PROJ-T456 before closing this issue.
```

5. **Block closure recommendation** if any test has Fail/Not Executed/Blocked status

## Notes
- Advisory only — user can override
- Applies to all ticket types
- Skip for non-testable tasks (documentation, config)

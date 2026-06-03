# Test Update Rule

## Trigger
`"test update for [CYCLE_KEY], comment to [ISSUE_KEY]"`

## Steps

1. Fetch all test executions for the given Zephyr test cycle
2. Get execution statuses and map IDs to names
3. Count executions by status (Pass/Fail/In Progress/Not Executed/Blocked)
4. For executions with comments, fetch the test case name
5. For each test case, fetch linked Jira issues
6. For each linked issue, fetch current status from Jira
7. Flag stale results: linked defect Resolved/Closed but test still Fail → mark as "⚠️ Stale — retest needed"
8. Post structured comment to specified Jira issue

## Comment Template

```
📊 Test Cycle Update: [CYCLE_KEY] – [Cycle Name]
Date: [YYYY-MM-DD]

| Status | Count |
|--------|-------|
| Pass   | X     |
| Fail   | X     |
| Blocked| X     |
| Not Executed | X |

| Test Case | Name | Status | Linked Issue | Issue Status | Comment |
|---|---|---|---|---|---|
| PROJ-T1 | Login Test | Pass ✅ | PROJ-100 | Done | — |
| PROJ-T2 | Download Test | Fail ❌ | PROJ-200 | Resolved | ⚠️ Stale |

⚠️ Stale Results:
- PROJ-T2: Linked defect PROJ-200 is Resolved but test still Fail. Retest recommended.

🚫 Blockers:
- [List blocked test cases and reasons]
```

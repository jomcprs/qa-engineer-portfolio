# Defect to Retest Cycle Rule

## Trigger
`"create retest cycle for [ISSUE_KEY]"` or when a defect is marked as fixed/ready for retest.

## Steps

1. **Fetch defect details** from Jira (summary, assignee, reporter, components)

2. **Query linked test cases** for the issue key

3. **If no test cases linked:**
   - Ask: "No test coverage. Want me to create a test case from the Steps to Replicate?"
   - If yes, follow regression test creation flow

4. **Create a test cycle:**
   - Name: `[Retest] {issue-key} - {short summary}`
   - Status: Draft
   - Planned start: today
   - Planned end: today + 3 business days
   - Owner: reporter of the defect (the tester)

5. **Create test executions** in the cycle for each linked test case:
   - Status: Not Executed
   - Assigned to: reporter of the defect

6. **Post Jira comment on the defect:**

```
🔄 Retest Cycle Created

Cycle: {cycle-key} — [Retest] {issue-key} - {summary}
Test Cases: {count} linked
Assigned To: {reporter name}
Due: {planned end date}

Please execute the linked test cases and update results in Zephyr.
```

7. **Transition the defect** to "In Retest" status if available (check transitions first)

## Notes
- Do NOT create duplicate retest cycles — check if one already exists
- If defect has an environment field, set the cycle's environment accordingly
- All linked test cases go into the same cycle

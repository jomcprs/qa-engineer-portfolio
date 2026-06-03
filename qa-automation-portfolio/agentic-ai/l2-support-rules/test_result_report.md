# Test Result Report Generation Rules

## Purpose
Generate structured test result reports from Zephyr Scale test cycles with full Jira traceability.

## Trigger Variants
- Single cycle: `"test result report for PROJ-R123"`
- Folder scan: `"test result report for folder [FOLDER_ID]"`

## Data Collection Steps

1. **Retrieve Test Cycle** — Fetch by key including name, status, planned dates, owner
2. **Retrieve Test Executions** — For each: test case key/name, status, executed by, date, comment, environment
3. **Retrieve Linked Jira Issues** — For each test case: linked issues with current status, assignee, priority, last updated
4. **Retrieve Comments** — Execution comments + latest Jira issue comments

## Report Structure

```markdown
## Test Cycle: [Cycle Name] ([Cycle Key])
- **Status:** [Draft/In Progress/Done]
- **Planned Period:** [Start] — [End]
- **Owner:** [Name]

### Summary
| Status | Count |
|--------|-------|
| Pass   | X     |
| Fail   | X     |
| Blocked| X     |

### Test Results

#### [Test Case Key] — [Test Case Name]
- **Result:** [Pass/Fail/Blocked]
- **Executed By:** [Name] on [Date]
- **Comment:** [Execution comment]

**Traceability:**
| Linked Issue | Type | Status | Priority | Assignee |
|---|---|---|---|---|
| PROJ-456 | Story | In Progress | High | J. Doe |
```

## Rules

- Show most recent Jira status at report time (not at execution time)
- Flag Fail results where linked issue is still Open/In Progress
- Note if issue resolved post-execution: `⚠️ Resolved post-execution — retest may be needed`
- Group results: Failures first, then Blocked, then Pass
- Include traceability matrix summary at end

## Output Format
- Markdown file
- Filename: `test-report-[CYCLE-KEY]-[YYYY-MM-DD].md`

# L2 Support Engineer — AI Playbooks & Rules

This folder contains Kiro steering rules and playbooks used for L2 support engineering workflows. These rules automate repetitive investigation, reporting, and ticket management tasks.

## Structure

```
l2-support-rules/
├── README.md                    ← You are here
├── rule_index.md                ← Trigger-to-rule mapping (master index)
├── l2_investigation_rules.md   ← Ticket investigation & root cause workflow
├── test_result_report.md       ← Generate test cycle result reports
├── test_update.md              ← Post execution status updates to Jira
├── test_coverage_check.md      ← Verify test coverage before closing tickets
├── defect_to_retest_cycle.md   ← Create retest cycles from resolved defects
├── jira_ticket_creation.md     ← Structured defect/bug ticket creation
└── wiki_creation_rules.md      ← Confluence documentation generation
```

## Rules Summary

| Rule | Purpose |
|------|---------|
| **L2 Investigation** | Analyze ticket → classify by component → search related Jira/Confluence → suggest fix → draft comment |
| **Test Result Report** | Generate markdown reports from Zephyr test cycles with full Jira traceability |
| **Test Update** | Post execution status summary to a Jira ticket from a test cycle |
| **Test Coverage Check** | Verify linked test cases exist and pass before closing any ticket |
| **Defect to Retest Cycle** | Auto-create Zephyr retest cycles when defects are marked fixed |
| **Jira Ticket Creation** | Enforce required fields (Steps/Expected/Actual), auto-link test cases |
| **Wiki Creation** | Validate space/parent, generate structured Confluence pages |

## How It Works

1. User triggers a rule via natural language prompt (e.g., "investigate PROJ-123")
2. Kiro matches the trigger to a rule from `rule_index.md`
3. The full rule is loaded and executed step by step
4. Output is posted to Jira/Confluence via MCP integration

## MCP Dependencies

These rules rely on MCP connections to:
- **Jira** — Read/create/comment on issues
- **Confluence** — Search/create wiki pages
- **Zephyr Scale** — Manage test cases, cycles, and executions

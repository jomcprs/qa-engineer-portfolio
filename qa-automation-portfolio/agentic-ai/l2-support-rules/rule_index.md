# Available Playbooks — Rule Index

When a task matches a trigger below, load the full rule before proceeding.

| Trigger Phrase / Context | Playbook File |
|---|---|
| "investigate [TICKET]" or L2 investigation request | l2_investigation_rules.md |
| "test update for [CYCLE], comment to [ISSUE]" | test_update.md |
| "generate test report" or "test result report for [CYCLE]" | test_result_report.md |
| "coverage check" or closing/resolving a ticket | test_coverage_check.md |
| "create retest cycle for [ISSUE]" or defect marked fixed | defect_to_retest_cycle.md |
| Creating a Jira Bug or Internal Defect | jira_ticket_creation.md |
| Creating a Confluence wiki page | wiki_creation_rules.md |

## Instructions

1. On trigger match, read the full playbook file before executing
2. Follow all steps and templates defined in the playbook
3. If unsure which playbook applies, ask the user
4. Multiple playbooks can apply to one task (e.g., ticket creation + coverage check)

## Auto-Register Rule

When creating a new rule:
1. Save the rule file to this directory
2. Add a trigger entry to this index table
3. Confirm to user: "Rule saved and registered in index."

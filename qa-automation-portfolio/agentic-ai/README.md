# Agentic AI for QA Automation

This folder demonstrates how AI agents (Kiro CLI) can be used to accelerate QA automation workflows through steering rules and MCP (Model Context Protocol) integrations.

## Structure

```
agentic-ai/
├── README.md              ← You are here
├── rules/                 ← QA Automation steering rules
│   ├── automation_rules.md
│   ├── code_review_rules.md
│   ├── commit_push_rules.md
│   ├── javadoc_rules.md
│   ├── prompt_rules.md
│   └── maintenance_rules.md
├── l2-support-rules/      ← L2 Support Engineer playbooks
│   ├── README.md
│   ├── rule_index.md
│   ├── l2_investigation_rules.md
│   ├── test_result_report.md
│   ├── test_update.md
│   ├── test_coverage_check.md
│   ├── defect_to_retest_cycle.md
│   ├── jira_ticket_creation.md
│   └── wiki_creation_rules.md
└── mcp-project/           ← MCP server/client configuration
    └── .kiro/settings/
        └── mcp.json       ← MCP tool connections (Jira, Confluence, etc.)
```

## What Are Steering Rules?

Steering rules are markdown files placed in `.kiro/steering/` that instruct the AI agent how to behave for specific tasks. They act as reusable "playbooks" that ensure consistent, high-quality output.

## Rules Summary

| Rule File | Purpose |
|-----------|---------|
| `automation_rules.md` | Naming conventions, code structure, wait constants, data flow, security |
| `code_review_rules.md` | Technical & functional review checklists, scoring criteria |
| `commit_push_rules.md` | Git commit message format, pre-push checklist, branch naming |
| `javadoc_rules.md` | JavaDoc formatting standards for public methods |
| `prompt_rules.md` | Pre-execution rule display, prompt templates for common tasks |
| `maintenance_rules.md` | Script fix workflow, root cause analysis, regression validation |

## MCP Integration

MCP (Model Context Protocol) allows the AI agent to directly interact with external tools:
- **Jira** — Search issues, create tickets, add comments, transition status
- **Confluence** — Search/read/create documentation pages
- **Zephyr Scale** — Sync test cases, manage test cycles

## How to Use

1. Copy `rules/` files into your project's `.kiro/steering/` directory
2. Configure `mcp.json` with your own credentials (never commit tokens!)
3. Use Kiro CLI with prompts like:
   - `Create automation script for TC-001`
   - `Perform code review of LoginTest.java`
   - `Commit changes for PROJ-123`

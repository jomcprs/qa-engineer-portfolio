# Git Commit & Push Rules

## Before You Commit

1. **Build passes** — No compile errors or warnings
2. **Tests pass** — Relevant tests execute successfully locally
3. **Code cleanup** — Remove unused imports, commented-out code, debug logs
4. **No secrets** — No credentials, tokens, or API keys in files
5. **Formatting** — Code follows project style guide

## Commit Message Format

```
[TYPE] - Description for TICKET-ID. Summary of changes.
```

### Types:
| Type | When to Use |
|------|-------------|
| `[AUTOMATION]` | Newly created test scripts |
| `[MAINTENANCE]` | Fixes or updates to existing scripts |
| `[REFACTOR]` | Code restructuring without behavior change |
| `[DOCS]` | Documentation updates |
| `[CONFIG]` | Configuration or build file changes |

### Examples:
```
[AUTOMATION] - Newly created script for TC-001. Login test with valid credentials validation.
[MAINTENANCE] - Fix for TC-015. Updated locators and added explicit waits.
[REFACTOR] - Extracted common navigation steps into NavigationFunctions class.
```

## Before You Push

- [ ] Review changes with `git diff`
- [ ] Stage only relevant files (no .idea/, target/, .env)
- [ ] Pull/rebase latest: `git pull --rebase origin main`
- [ ] Verify no accidental files in staging

## Branch Naming

Format: `username_TICKET-ID`

Examples:
- `jdoe_TC001`
- `jdoe_framework-setup`

## Protected Branches

- Never push directly to `main` or `stage`
- Create feature branch → Push → Create Pull Request
- PR must include: assignee, reviewer, linked ticket

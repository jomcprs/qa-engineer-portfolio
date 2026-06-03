# Prompt Execution Rules

## Purpose
Before executing any prompt, display which steering rules will be applied so users can verify correct behavior.

## Pre-Execution Format

```
📋 Rules Activated:
  ✅ [rule_file.md] — [Brief description]
  ⬜ No steering rules matched (if none apply)

🔧 Action: [What will be done]
```

## Rule Mapping

| Prompt Type | Rules Applied |
|-------------|--------------|
| New script creation | `automation_rules.md` |
| Script maintenance/fix | `maintenance_rules.md`, `automation_rules.md` |
| Technical code review | `code_review_rules.md` |
| Functional code review | `code_review_rules.md` |
| JavaDoc formatting | `javadoc_rules.md` |
| Git commit/push | `commit_push_rules.md` |
| General questions | ⬜ No rules needed |

## Standard Prompt Templates

### New Script Creation
```
Create automation script for [TEST_CASE_ID] - [Summary]
```

### Script Maintenance
```
Fix failing script "[ScriptName]" - [Error description]
```

### Technical Review
```
Perform technical review of "[ScriptName]"
```

### Functional Review
```
Perform functional review of "[ScriptName]" against test case "[TC_ID]"
```

### JavaDoc Formatting
```
Format JavaDoc for all methods in [FilePath]
```

### Git Commit
```
Commit changes for [TICKET_ID]
```

## Guidelines

1. Always show rules check before executing
2. If multiple rules apply, list all
3. If no rules match, explicitly state none needed
4. When action is ambiguous, ask user for clarification

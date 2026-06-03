# Jira Ticket Creation Rules

## Required Fields Validation (Bug & Internal Defect)

Before creating a Bug or Internal Defect, verify input contains:
1. **Steps to Replicate** — Clear, numbered steps
2. **Expected Result** — What should happen
3. **Actual Result** — What actually happens

**If any are missing:** List missing fields and ask user to provide them. Do NOT create the ticket.

## Description Format Rules

- Do NOT include "Type" or "Environment" in description body (use Jira fields)
- No headings (h1–h4) — use normal font size
- Only bold section headers: *Steps to Replicate:*, *Expected Result:*, *Actual Result:*
- Use numbered lists for steps
- Everything else is plain text

## Description Template

```
*Steps to Replicate:*
1. Step 1
2. Step 2
3. ...

*Expected Result:*
[What should happen]

*Actual Result:*
[What actually happens]

Workaround: (if applicable)
[Workaround details]

Notes: (if applicable)
[Additional context]
```

## Auto-Append Footer
Always append at end of description:
```
----
_KIRO GENERATED_
```

## Auto-Add Label
Always add label `KIRO_GENERATED` to every ticket created through Kiro.

## Auto-Link Existing Test Cases (Bug/Defect only)

After creating a Bug or Defect:
1. Confirm no test cases are linked yet
2. Search Zephyr for test cases matching component or keywords from summary
3. If matches found, list them and ask: "Want me to link these?"
4. If user confirms, create the links
5. If no matches, ask: "Want me to create a regression test case from the Steps to Replicate?"

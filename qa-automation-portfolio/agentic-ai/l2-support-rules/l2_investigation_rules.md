# L2 Investigation Rules

## Workflow Goal
Analyze ticket details → Classify by component(s) → Find related Jira tickets and Confluence articles → Suggest fix → Draft Jira comment

## Supported Ticket Types
Applies to all Jira ticket types: Bug, Task, Story, Sub-task, Incident, Change Request, Service Request, and custom types.

## Investigation Steps

### Step 1: Extract Ticket Details
- Ticket ID and type
- Issue description
- Error messages/codes
- Components field (all values)
- Timeline (start time, frequency)
- Customer impact

### Step 2: Component & Environment Classification
- Read all values from the Components field
- Use component values to determine environment/domain
- For multi-component tickets, note all components
- Fall back to tags, description keywords, and error patterns if Components is empty

### Step 3: Search Related Jira Tickets

**Primary search: Component-based**
- Find tickets with same component value(s), last 6 months
- Return ALL ticket types (don't filter — different types can share root cause)
- For multi-component tickets, search each separately then merge

**Secondary search: Content-based**
- Use error messages and summary keywords
- Catches cross-component issues
- Deduplicate across both methods

**Relevance ranking:**
1. Same component + same type + similar content
2. Same component + different type + similar content
3. Same component + different type + different content
4. Different component + same type + similar content
5. Different component + different type + similar content

### Step 4: Search Confluence Knowledge Base

**Primary:** Pages tagged/titled with component name
**Secondary:** Error codes, known issues pages, documented solutions

### Step 5: Analyze and Suggest Fix
- Compare with similar resolved tickets
- Reference Confluence documentation
- For multi-component issues, identify root cause vs symptom
- Propose solution steps
- Note if escalation needed

### Step 6: Draft Jira Comment

## Comment Template

```
🔍 **Investigation Summary**

**Component(s):** [Component1, Component2]
**Root Cause:** [Brief cause]

📋 **Related Resources**
• Tickets (component match): [TICKET-ID], [TICKET-ID]
• Tickets (content match): [TICKET-ID]
• Documentation: [Confluence URL]

🔧 **Recommended Fix**
1. [Step 1]
2. [Step 2]

⏭️ **Next Steps**
[Action required]
```

## New Issue Handling

When no related tickets or documentation are found:

1. Flag as new/first occurrence
2. Expand search beyond 6 months and across all components
3. Recommend escalation path (L3, SME for the component)
4. Recommend creating Confluence page to document resolution

```
⚠️ **New Issue Detected**
No prior occurrences found. Searches performed:
• Component match (last 6 months): 0 results
• Expanded search (12+ months): 0 results
• Content match (error keywords): 0 results
• Confluence docs: 0 results

🔧 **Recommended Actions**
1. Escalate to L3 / engage SME for [Component]
2. Collect full logs and environment details
3. After resolution, create Confluence page documenting this issue
```

## Notes
- Logs will be manually provided for analysis
- Focus on ticket details and knowledge base research first

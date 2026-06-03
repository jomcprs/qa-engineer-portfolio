# Maintenance Rules

## When to Apply
- Fixing a failing automation script
- Updating locators due to UI changes
- Refactoring existing code for stability
- Adding missing validations or steps

## Maintenance Workflow

1. **Identify Root Cause** — Read error logs, identify failing step
2. **Analyze Impact** — Determine if fix is isolated or affects shared functions
3. **Implement Fix** — Apply minimal changes to resolve the issue
4. **Validate** — Run the script end-to-end after fix
5. **Regression Check** — Ensure related scripts still pass
6. **Document** — Update comments/JavaDoc if behavior changed

## Common Fix Patterns

### Locator Changes
- Update the Page class locator constant
- Verify with browser DevTools first
- Prefer stable locators: ID > CSS > XPath

### Wait/Timing Issues
- Replace `pause()` / `Thread.sleep()` with explicit waits
- Use `ExpectedConditions` for element state checks
- Increase timeout constant if environment is slow

### Data Issues
- Verify test data still valid in the environment
- Update Constants or Excel data files
- Check precondition scripts for stale data

### Flow Changes
- Map new UI flow step by step
- Update Functions class with new navigation logic
- Add screenshots at new verification points

## Fix Validation Checklist

- [ ] Script passes end-to-end locally
- [ ] No new compilation warnings introduced
- [ ] Related/dependent scripts still pass
- [ ] Screenshots captured at fix points
- [ ] Commit message follows `[MAINTENANCE]` format

## Do NOT

- Change test logic without verifying against test case
- Remove assertions without justification
- Add `try-catch` to suppress failures silently
- Skip regression validation on shared functions

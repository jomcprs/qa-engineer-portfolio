# JavaDoc Formatting Rules

## Required Format

All public methods must include JavaDoc:

```java
/**
 * Brief description of what the method does
 * @author developerName
 * @since MM/DD/YYYY
 * @param paramName ParamType
 * @return returnVar ReturnType
 */
```

## Rules

### Parameter Format
- `@param paramName Type` — name first, then type
- No descriptions or semicolons after type

❌ `@param username String; the user's login name`
✅ `@param username String`

### Return Format
- `@return variableName Type`

❌ `@return returns true if login succeeds`
✅ `@return loginSuccess boolean`

### Annotation Order
1. `@author` — Developer name/ID
2. `@since` — Date created (MM/DD/YYYY)
3. `@param` — Parameters (one per line)
4. `@return` — Return value

### Omit Unavailable Annotations
If a method has no params or return, skip those annotations:

```java
/**
 * Refreshes the current page
 * @author jdoe
 * @since 06/03/2026
 */
public static void refreshPage() {
    driver.navigate().refresh();
}
```

### Full Example

```java
/**
 * Logs into the application with provided credentials
 * @author jdoe
 * @since 06/03/2026
 * @param username String
 * @param password String
 * @return loginSuccess boolean
 */
public static boolean login(String username, String password) {
    // implementation
    return loginSuccess;
}
```

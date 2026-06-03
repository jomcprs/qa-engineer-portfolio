# QA Automation Skill Tracker & Roadmap

## Status Legend
- [ ] Not Started
- [~] In Progress
- [x] Completed

---

## 1. JAVA CODING PRACTICE

### Data Types & Variables
- [ ] Primitive types (int, double, char, boolean)
- [ ] Wrapper classes (Integer, Double, String)
- [ ] Type casting and parsing

### Strings
- [ ] String manipulation (reverse, substring, charAt)
- [ ] StringBuilder and StringBuffer
- [ ] String comparison (equals vs ==)
- [ ] Regex patterns

### Arrays
- [ ] 1D and 2D arrays
- [ ] Array sorting and searching
- [ ] Array manipulation (merge, rotate, duplicate removal)

### Numbers
- [ ] Prime, Fibonacci, factorial
- [ ] Armstrong, palindrome numbers
- [ ] Number conversions (binary, hex)

### Palindrome
- [ ] String palindrome
- [ ] Number palindrome
- [ ] Sentence palindrome

### Patterns (Pyramid, Reverse, Diamond)
- [ ] Star pyramid and inverted pyramid
- [ ] Number triangle patterns
- [ ] Diamond and hollow diamond
- [ ] Reverse patterns

### Collections (List, HashMap, Set)
- [ ] ArrayList - add, remove, iterate, sort
- [ ] LinkedList - insertions, deletions
- [ ] HashMap - put, get, iterate, key/value operations
- [ ] HashSet - unique elements, union, intersection
- [ ] TreeMap - sorted key order
- [ ] Iterating collections with for-each and Iterator

### Sorting & Searching
- [ ] Bubble, Selection, Insertion sort
- [ ] Binary search
- [ ] Collections.sort with Comparator

### Recursion
- [ ] Factorial, Fibonacci
- [ ] Tower of Hanoi
- [ ] Recursive string operations

### OOP
- [ ] Classes, objects, constructors
- [ ] Inheritance and polymorphism
- [ ] Abstraction and interfaces
- [ ] Encapsulation with getters/setters

### File I/O
- [ ] Read/write text files
- [ ] CSV file parsing
- [ ] Properties file loading

### Mini-Projects
- [ ] Console calculator
- [ ] Bank account simulator
- [ ] Student grade management

---

## 2. SELENIUM FRAMEWORK (Modified POM Pattern)

### Framework Structure
- [ ] BaseClass with wrapper methods
- [ ] Pages (locator-only classes)
- [ ] Functions (action methods using page locators)
- [ ] Constants (URLs, test data, selectors)
- [ ] Contexts (data holder POJOs)
- [ ] Preconditions (data preparation before tests)
- [ ] Scripts (test classes with @Test methods)
- [ ] Plan (TestNG XML suite files)

### Web Element Practice with Data Types

#### Text Input (String)
- [ ] Enter text, clear, getAttribute("value")
- [ ] Input validation (maxlength, placeholder)

#### Buttons (void/boolean)
- [ ] Click, isEnabled, isDisplayed
- [ ] Submit vs click behavior

#### Dropdowns - Select (List<String>)
- [ ] selectByVisibleText, selectByValue, selectByIndex
- [ ] Get all options as List<String>
- [ ] Multi-select handling

#### Checkboxes (boolean / List<Boolean>)
- [ ] Check/uncheck, isSelected
- [ ] Collect checkbox states into List<Boolean>

#### Radio Buttons (String / Map<String, Boolean>)
- [ ] Select, verify selected
- [ ] Store radio group state in HashMap<String, Boolean>

#### Links (List<String> / HashMap<String, String>)
- [ ] Get all link texts into List
- [ ] Store link text -> href in HashMap

#### Tables (List<List<String>> / List<Map<String, String>>)
- [ ] Extract column data as List<String>
- [ ] Extract row as HashMap<String, String> (header -> value)
- [ ] Extract full table as List<Map<String, String>>
- [ ] Search/filter table data

#### Dynamic Elements (String formatting)
- [ ] Parameterized XPaths with String.format
- [ ] Dynamic locators using BaseClass.dynamicElement()

#### Alerts & Modals (String)
- [ ] Accept, dismiss, getText from alerts
- [ ] Modal interaction and verification

#### Frames & Windows (List<String>)
- [ ] Switch between frames
- [ ] Window handles as List<String>
- [ ] Multi-window navigation

### Collections in Selenium Automation

#### Using ArrayList
- [ ] Store multiple search results
- [ ] Collect table column values
- [ ] Store dropdown options for validation
- [ ] Capture all error messages on a page

#### Using HashMap
- [ ] Map field names to values for form fill (Map<String, String>)
- [ ] Map element names to enabled states (Map<String, Boolean>)
- [ ] Map table headers to row data (Map<String, String>)
- [ ] Store test data as key-value pairs for data-driven tests
- [ ] Map page names to URLs for navigation validation

#### Using LinkedHashMap (Ordered)
- [ ] Store form fields in display order
- [ ] Track step execution order with status

---

## 3. API TESTING (RestAssured)

- [ ] GET, POST, PUT, DELETE requests
- [ ] Path/query parameters
- [ ] Request/response body with POJOs
- [ ] Authentication (Basic, Bearer token)
- [ ] Response validation (status, body, headers)
- [ ] JSON schema validation

---

## 4. PERFORMANCE TESTING (JMeter)

- [ ] Thread groups and samplers
- [ ] HTTP request configuration
- [ ] Assertions and listeners
- [ ] Load test report generation

---

## 5. SQL PRACTICE

- [ ] CRUD operations
- [ ] JOINs (INNER, LEFT, RIGHT)
- [ ] Subqueries and aggregation
- [ ] Indexes and performance

---

## 6. CI/CD

- [ ] GitHub Actions workflow for Maven tests
- [ ] Test reporting integration
- [ ] Scheduled test runs

---

## 7. AGENTIC AI

- [ ] Kiro steering rules for automation
- [ ] MCP server/client project
- [ ] AI-assisted test creation workflow

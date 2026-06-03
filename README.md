# 🚀 QA Automation Portfolio

> End-to-end QA engineering showcase — from Java fundamentals to AI-assisted test automation.

[![Java](https://img.shields.io/badge/Java-8+-orange?logo=java)](https://www.java.com)
[![Selenium](https://img.shields.io/badge/Selenium-3.x-green?logo=selenium)](https://www.selenium.dev)
[![TestNG](https://img.shields.io/badge/TestNG-6.x-red)](https://testng.org)
[![RestAssured](https://img.shields.io/badge/RestAssured-5.x-green)](https://rest-assured.io)
[![AI-Assisted](https://img.shields.io/badge/Agentic_AI-Kiro_CLI-purple)](https://kiro.dev)

---

## 🎯 What This Demonstrates

| Area | What I Built |
|------|-------------|
| **Selenium Framework** | Modified POM architecture (Pages → Functions → Constants → Contexts → Scripts) used in enterprise-scale automation |
| **Java Coding** | 12 topic areas from data structures to OOP — focused on real test automation patterns |
| **API Testing** | RestAssured + Postman collections for full CRUD and auth flows |
| **AI-Assisted QA** | Kiro steering rules that automate L2 investigation, code reviews, test reporting, and ticket management |
| **L2 Support Playbooks** | AI-powered investigation workflow: ticket analysis → knowledge search → root cause → auto-comment |
| **CI/CD** | GitHub Actions pipelines for automated test execution |

---

## 📁 Project Structure

```
qa-automation-portfolio/
├── selenium-framework/        → Enterprise-pattern Selenium + TestNG framework
├── api-testing/               → RestAssured API test suite
├── java-coding/               → Core Java coding exercises (12 topics)
├── agentic-ai/
│   ├── rules/                 → AI agent rules for automation engineering
│   └── l2-support-rules/      → AI playbooks for L2 support investigation
├── performance-testing/       → JMeter load test scripts
├── sql-scripts/               → Database query practice
├── ci-cd/                     → GitHub Actions workflows
└── docs/                      → Test plans, cases, skill tracker
```

---

## 🔥 Highlights

### Modified POM Framework
Not your typical Page Object Model. This uses the **Functions/Pages separation pattern** seen in large-scale enterprise automation — where Pages are locator-only repositories and Functions contain all action logic. Includes:
- `BaseClass` with wrapper methods (await, dynamicElement, screenshot)
- `Contexts` for test data isolation
- `Preconditions` for data preparation
- TestNG XML plans for suite orchestration

### Agentic AI for QA
Steering rules that turn an AI agent into a QA co-pilot:
- **Investigate a ticket** → AI searches Jira + Confluence, classifies by component, suggests fix, drafts comment
- **Code review** → Automated technical + functional review with scoring
- **Test reporting** → Generates full traceability reports from Zephyr test cycles
- **Defect workflows** → Auto-creates retest cycles when defects are resolved

### Collections in Automation
Practical use of `List<String>`, `HashMap<String, String>`, and `List<Map>` for:
- Extracting table data as structured collections
- Data-driven form filling from HashMaps
- Element state tracking across page interactions

---

## 🛠️ Tech Stack

- **Languages:** Java 8+
- **UI Automation:** Selenium WebDriver, TestNG, WebDriverManager
- **API Testing:** RestAssured, Postman/Newman
- **Build:** Maven
- **CI/CD:** GitHub Actions
- **Performance:** Apache JMeter
- **AI Tools:** Kiro CLI, MCP (Jira/Confluence/Zephyr Scale)
- **Logging:** Log4j2, AssertJ

---

## 📫 About Me

QA Engineer with hands-on experience in enterprise test automation, L2 support engineering, and AI-assisted workflows. Building tools that make testing faster, smarter, and more reliable.

---

*This portfolio is actively maintained and expanded.*

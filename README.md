# Nexus QA sample repo

A small, fake "Shop" app whose only job is to give Nexus QA something to index. Nothing here
builds or runs; every file exists to exercise one reader. The counts below are what Nexus QA's
own parsers produced against this exact tree.

## Tests — 7 tests, 3 page objects, 4 step definitions, 3 scenarios

| Path | What Nexus QA should find |
|---|---|
| `app/src/test/java/.../tests/LoginTest.java` | 3 tests (the `@ParameterizedTest` counts once), tags `@smoke` / `@regression` |
| `app/src/test/java/.../tests/CartTest.java` | 2 tests |
| `app/src/androidTest/kotlin/.../SearchTest.kt` | 2 Kotlin tests (one with a backticked name) |
| `app/src/androidTest/kotlin/.../SearchRobot.kt` | page object (`*Robot`) |
| `app/src/test/java/.../pages/LoginPage.java` | page object, 6 locators from `@AndroidFindBy` / `@iOSXCUITFindBy` |
| `app/src/test/java/.../pages/CartScreen.java` | page object, 4 locators, one `<computed>` (HIGH risk) |
| `app/src/test/java/.../steps/CheckoutSteps.java` | 4 Cucumber step definitions |
| `app/src/test/resources/features/checkout.feature` | 1 feature, 3 scenarios (the Outline counts once) |

**Unbound steps: 2.** `I pay with a saved card` has no step definition on purpose.
`my cart shows <count> item(s)` is also reported, although `my cart shows {int} item(s)`
implements it — the Outline placeholder is not substituted before matching.

## App map

| Path | Screens | Routes |
|---|---|---|
| `app/src/main/res/navigation/nav_graph.xml` | 7 (sign_in … orders) | 8 |
| `app/src/main/java/.../ui/ShopNavHost.kt` | 7 (adds `profile`) | 7 |
| `web/src/App.tsx` | 6 (`/` is not a screen) | 0 — React links need the AI route reader |

## Reports

| Path | Contents |
|---|---|
| `reports/test-results/TEST-*.xml` | JUnit: 5 results, 1 failure, 1 error |
| `reports/cucumber/cucumber.json` | 2 scenarios, one with an undefined step |

# Swag Labs Automation Framework
**Selenium WebDriver + TestNG + Page Object Model**

## Project Structure
```
src/test/java/
├── base/
│   └── BaseTest.java          → Browser setup & teardown
├── pages/
│   ├── LoginPage.java         → Login page locators & actions
│   ├── InventoryPage.java     → Inventory page locators & actions
│   └── CartPage.java          → Cart page locators & actions
└── tests/
    ├── LoginTest.java         → Login test cases (TC01–TC03)
    ├── InventoryTest.java     → Inventory test cases (TC04–TC09)
    └── CartTest.java          → Cart test cases (TC10–TC12)
```

## Test Cases

| TC ID | Class | Description |
|-------|-------|-------------|
| TC01 | LoginTest | Successful login redirects to /inventory.html |
| TC02 | LoginTest | Invalid credentials show correct error message |
| TC03 | LoginTest | Empty password shows "Password is required" |
| TC04 | InventoryTest | Page title is "Swag Labs" |
| TC05 | InventoryTest | Cart icon is displayed |
| TC06 | InventoryTest | 6 products are displayed |
| TC07 | InventoryTest | LinkedIn icon opens linkedin URL |
| TC08 | InventoryTest | Facebook icon opens facebook URL |
| TC09 | InventoryTest | Twitter icon opens x.com URL |
| TC10 | CartTest | Cart is empty after login |
| TC11 | CartTest | 3 specific products added to cart correctly |
| TC12 | CartTest | Removing item updates inventory button states |

## How to Run
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=LoginTest
mvn test -Dtest=InventoryTest
mvn test -Dtest=CartTest
```

## Prerequisites
- Java 11+
- Maven 3.6+
- Google Chrome installed

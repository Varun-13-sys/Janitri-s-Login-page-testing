
---

## ⚙ Prerequisites
- Install **Java JDK 21** or higher  
- Install **Eclipse IDE**  
- Install **Maven** (or use Eclipse’s built-in Maven)  
- Install **Google Chrome** (latest version)

---

## 📥 Setup in Eclipse
1. **Clone or download** this project.
2. Open **Eclipse** → `File` → `Import` → `Existing Maven Projects`.
3. Select the project folder → Click **Finish**.
4. Right-click the project → `Maven` → `Update Project`.
5. Ensure Maven dependencies are downloaded:
   - Selenium Java
   - TestNG
   - WebDriverManager

---

## ▶ Running the Tests
1. Open **`LoginTests.java`** in `com.janitri.tests`.
2. Right-click inside the file → `Run As` → `TestNG Test`.
3. Chrome browser will open and run the test cases:
   - Check if login button is enabled when fields are empty
   - Check if password field is masked
   - Check if invalid login shows error message

---

## 🧪 Test Cases
| Test Name | Description |
|-----------|-------------|
| `testLoginButtonDisabledWhenFieldsEmpty` | Validates login button state. |
| `testPasswordMaskedByDefault` | Ensures password input is hidden by default. |
| `testInvalidLoginShowsErrorMsg` | Checks error message on wrong credentials. |

---

## 📌 Notes
- If Chrome shows **"Allow Notifications"** popup, test may fail for invalid login. You can manually allow notifications or disable them in browser settings.
- You can adjust Chrome options inside `BaseTest.java` to change browser behavior.
- Ensure stable internet connection while running tests.

---

## 🏁 Next Steps
- Add more test cases for valid login, logout, and other features.
- Integrate into CI/CD pipeline (Jenkins, GitHub Actions, etc.).
- Add reporting using **Extent Reports** or **Allure Reports**.
"""

# Save to file
readme_path = "/mnt/data/README.md"
with open(readme_path, "w", encoding="utf-8") as f:
    f.write(readme_content)

readme_path

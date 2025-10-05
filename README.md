# ActivityResultHandling

**Demonstrates passing objects between activities and implementing custom result codes in Android.**

---

## 📂 Table of Contents

- [Overview](#overview)  
- [Features](#features)  
- [Architecture / Flow](#architecture--flow)  
- [Setup](#setup)  
- [Usage](#usage)  
- [Custom Result Codes](#custom-result-codes)  
- [Screenshots / Demo](#screenshots--demo)  
- [License](#license)  

---

## 🔍 Overview

This sample app shows how to:

- Pass a custom object (e.g. `User`) from one activity to another  
- Validate data in the second activity  
- Return different result codes depending on validation outcomes  
- Handle the result in the calling activity  

---

## ✅ Features

- Use of `Serializable` or `Parcelable` to pass objects  
- Custom result codes such as `RESULT_SUCCESS`, `RESULT_INVALID_EMAIL`, `RESULT_INVALID_CONTACT`, `RESULT_VALIDATION_FAILED`  
- Validation logic (e.g. email format, contact length, password match)  
- Use of `ActivityResultLauncher` and the modern Activity‑result API  
- Clear separation of logic for input, validation, and result handling  

---

## 🧩 Architecture / Flow

1. **Activity A** (caller)  
   - Presents a form (name, contact, email, password)  
   - On submit, builds a `User` object and launches **Activity B** expecting a result  

2. **Activity B** (validator)  
   - Retrieves the `User` object from intent  
   - Performs validation checks  
   - Returns a specific result code and optional data or error message  

3. **Activity A**  
   - Receives the result and acts accordingly (show user data, display errors, etc.)

---

## 🛠 Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/himanshi-gupta/ActivityResulthandling.git
   ```

2. Open it in Android Studio.  
3. Make sure your `User` class implements either `Serializable` or `Parcelable`.  
4. Run on an Android device or emulator (API level 21+ recommended).

---

## 🎯 Usage

- Fill all fields in Activity A  
- Tap **Submit**  
- Activity B will validate:
  - If contact not 10 digits → returns `RESULT_INVALID_CONTACT`  
  - If email invalid → returns `RESULT_INVALID_EMAIL`  
  - If password matches a predefined value → returns `RESULT_SUCCESS` with `User` object  
  - Else → returns `RESULT_VALIDATION_FAILED` with error message  
- In Activity A, depending on the result code:
  - Show user info  
  - Display specific error toast  

---

## 🔢 Custom Result Codes

| Code                            | Meaning                            |
|--------------------------------|-------------------------------------|
| `RESULT_SUCCESS`               | Validation passed, valid user       |
| `RESULT_INVALID_EMAIL`         | Email format is invalid             |
| `RESULT_INVALID_CONTACT`       | Contact number length invalid       |
| `RESULT_VALIDATION_FAILED`     | Generic validation failure          |

You may define these in a `companion object` in **Activity B**, so they are easily referenced from Activity A.

---

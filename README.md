# 🧮 Compose Calculator App

A modern Android Calculator application built using **Jetpack Compose** and **MVVM architecture**.  
This app integrates with the **MathJS Public API** to perform real-time calculations and maintains a local calculation history.

---

## 🚀 Features

- ✨ Built with Jetpack Compose (Material 3)
- 🏗 Clean MVVM Architecture
- 🌐 Retrofit API Integration (MathJS Public API)
- 📜 Local History Tracking
- ⏳ Loading Indicator
- ❌ Error Handling
- ⌫ Delete (Backspace) Support
- 🎨 Modern UI Design
- 📱 Responsive Layout

---

## 🧠 Architecture Overview

The app follows the **MVVM (Model-View-ViewModel)** pattern:

UI (Compose Screen)
↓
ViewModel
↓
Repository
↓
Retrofit (API Layer)
↓
MathJS Public API


### 🔹 Why MVVM?

- Clean separation of concerns
- Scalable structure
- Maintainable codebase
- Industry-standard architecture

---

## 📂 Project Structure

com.sankar.samplees
│
├── data/
│ ├── model/
│ ├── remote/
│ └── repository/
│
├── viewmodel/
│
├── ui/
│ ├── screen/
│ └── theme/
│
└── MainActivity.kt


---

## 🌐 API Used

This project uses the **MathJS Public API**:


The API returns the calculated result as plain text.

---

## 🛠 Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- Retrofit
- Coroutines
- Material 3

---

## 📱 App Behavior

- If the expression is only a number → The result displays the same number.
- If the expression contains operators (+, -, ×, ÷) → The API calculates the result.
- Each successful calculation is stored in history with timestamp.
- Delete button removes last character.
- Clear button resets the expression.
- Displays loading indicator while calculating.
- Shows error message if API fails.

---

## 🔥 Key Learnings From This Project

- Compose Layouts (Column, Row, LazyColumn)
- State Management in Compose
- ViewModel Integration
- Retrofit with Scalars Converter
- Handling Loading & Error States
- Real device API debugging
- Git & GitHub integration

## 👨‍💻 Author

**Siva Sankar Aavati**

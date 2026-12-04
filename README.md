# Mintly

A modern personal budget and expense tracker Android app built with **Jetpack Compose**, **Material 3 (Material You)**, and **Room (SQLite)**.

![Mintly Poster](docs/screenshots/mintly_poster.png)

---

## Features

- **Material You Dynamic Color:** Automatically adapts to your device's wallpaper palette on Android 12+ (with a custom emerald-teal fallback for older versions) and supports Light & Dark mode.
- **First-Launch Onboarding:** Smooth `SplashScreen` startup leading into a Welcome screen and `ModalBottomSheet` profile setup (name, email, local currency, and monthly budget).
- **Balance & Budget Overview:** Hero summary card displaying total balance, income, expenses, and a live monthly budget progress indicator.
- **Income & Expense Tracking:** Add transactions with a segmented Expense/Income selector, title, amount, and note; delete transactions directly from the list.
- **Floating Pill Navigation Bar:** Animated Material 3 floating pill navigation bar for switching between Home and Profile.
- **Offline SQLite Persistence:** Powered by Room with `Flow`-based reactive updates and schema migrations (`MIGRATION_1_2`, `MIGRATION_2_3`).

---

## Screenshots

| Welcome | Setup Profile | Dashboard | New Transaction |
| :---: | :---: | :---: | :---: |
| ![Welcome](docs/screenshots/welcome.jpg) | ![Setup Profile](docs/screenshots/setup_profile.jpg) | ![Dashboard](docs/screenshots/home.jpg) | ![New Transaction](docs/screenshots/new_transaction.jpg) |

---

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose, Material 3, Custom Typography (`Montserrat` + `Plus Jakarta Sans`)
- **Architecture:** MVVM (`AndroidViewModel` + `StateFlow` + `combine`)
- **Database:** Room (SQLite) with KSP & Migrations
- **Startup:** Android `core-splashscreen` API

---

## Project Structure

```text
app/src/main/java/com/uvindu/budgettracker/
├── MainActivity.kt
├── data/
│   ├── AppDatabase.kt
│   ├── Migrations.kt
│   ├── TransactionDao.kt
│   ├── TransactionEntity.kt
│   ├── UserDao.kt
│   └── UserEntity.kt
├── model/
│   ├── Transaction.kt
│   ├── TransactionType.kt
│   └── User.kt
├── viewModel/
│   └── BudgetViewModel.kt
└── ui/
    ├── HomeScreen.kt
    ├── ProfileScreen.kt
    ├── WelcomeScreen.kt
    ├── components/
    │   ├── AddTransactionDialog.kt
    │   ├── BalanceSummaryCard.kt
    │   ├── BottomBar.kt
    │   ├── ProfileSetupDialog.kt
    │   ├── TransactionItem.kt
    │   └── UserProfileCard.kt
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

---

## Getting Started

1. Clone the repository and open `/home/uvindu/Projects/BudgetTracker` in **Android Studio**.
2. Let Gradle sync finish.
3. Run on an Android emulator or physical device (Android 8.0 / API 26+).

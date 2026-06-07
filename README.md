# Smart Expense Tracker

Cross-platform expense tracking app built with **Kotlin Multiplatform (KMM)**. Shared business logic parses natural language input using **OpenAI** and categorizes expenses automatically.

## Features

- Natural language expense input (`"Spent 450 on lunch at Starbucks"`)
- LLM-powered parsing into amount, category, merchant, and description
- Shared KMM module for models, repository, networking, and ViewModel
- Android Compose UI with expense list, totals, and category breakdown
- iOS framework target ready for a future SwiftUI shell

## Architecture

```
shared/                  # KMM shared logic
├── model/               # Expense, ExpenseCategory
├── ai/                  # ParsedExpense DTO
├── network/             # OpenAI API client (Ktor)
├── repository/          # ExpenseRepository + in-memory impl
├── viewmodel/           # ExpenseViewModel + UI state
└── AppContainer.kt      # Dependency wiring

androidApp/              # Android Compose UI
```

## Tech Stack

- Kotlin Multiplatform
- Jetpack Compose + Material 3
- Ktor Client
- kotlinx.serialization
- kotlinx.coroutines + StateFlow
- OpenAI GPT-4o-mini

## Setup

1. Open the project in Android Studio:
   ```
   /Users/vishaltulsani/SmartExpenseTracker
   ```

2. Copy the example config:
   ```bash
   cp local.properties.example local.properties
   ```

3. Add your Android SDK path and OpenAI API key to `local.properties`:
   ```properties
   sdk.dir=/Users/YOUR_USERNAME/Library/Android/sdk
   OPENAI_API_KEY=sk-your-key-here
   ```

4. Sync Gradle and run the `androidApp` configuration on an emulator or device.

## Build from terminal

```bash
./gradlew :androidApp:assembleDebug
./gradlew :shared:testDebugUnitTest
```

## Example inputs

- `Paid 1200 for Uber to airport`
- `Bought groceries for 850 at Big Bazaar`
- `Netflix subscription 649`
- `Coffee 180 at Blue Tokai`

## Resume bullet

Built a cross-platform expense tracker with KMM shared logic and LLM-powered natural language parsing, featuring automated categorization, expense analytics, and a Compose Material 3 Android client.

## Next steps

- Add SQLDelight persistence in `shared`
- Build iOS SwiftUI app using the `shared` framework
- Add offline fallback parser for common patterns
- Sync to a backend API on AWS

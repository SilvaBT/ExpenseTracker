
**Personal Expense Tracker**
Student Information
Field	Details
Student Name	Silvanus Oluwatobi Ilupeju
Matriculation Number	U24CP2013
Personalised Parameter (N)	2013
Course Project	Lab 2 – Personal Expense Tracker


1. Project Overview
   Personal Expense Tracker is an Android application developed to help users record, manage and monitor their personal expenses.
   The application provides an offline-first expense management system through which users can add, view, edit and delete expense records. Each expense contains an amount, category, date and optional note.
   It also provides date-range filtering, monthly expense summaries, automatic date selection and an undo mechanism for deleted records.
   The application uses a local Room database to ensure that expense records remain accessible without an internet connection.

2. Technology Stack
   The application was developed using the following technologies:
   Technology	                        Purpose
   Kotlin-	                     Primary programming language
   Android Studio-	             Development environment
   Jetpack Compose-	            Declarative user interface
   Material 3-	                  UI components and design system
   Room Database-	               Local data persistence
   ViewModel-	                  UI-related state management
   StateFlow-	                  Reactive UI state updates
   Kotlin Flow-	               Asynchronous data observation
   Repository Pattern-	         Data access abstraction
   Java Time API-	               Date calculations and formatting

3. Core Application Features
   3.1 Expense Management
* Add new expense records.
* Edit existing expense records.
* Delete expense records.
* Record expense amounts, categories, dates and optional notes.

  3.2 Date-Range Filtering
* Filter expenses using a selected date range.
* Display the total amount for filtered expenses.
* Display the current month’s expense total.
* Apply a personalized default date range on application launch.

  3.3 Date Picker
* Select expense dates using Material 3 DatePickerDialog.
* Display selected dates in the expense form.
* Display expense dates in the expense list.
* Automatically initialize the date picker with the personalized default date.

   3.4 Delete and Undo
* Delete existing expense records.
* Display a Snackbar notification after deletion.
* Restore deleted expenses using the Undo action.
* Apply a personalized six-second undo period.

   3.5 Offline Data Persistence
* Store expense records locally using Room.
* Retain records after application restart.
* Preserve expense information across device rotation.
* Update displayed totals when expense records change.

4. Personalised Assignment Requirements
   The application uses the matriculation number parameter:
   N = 2013
   The laboratory manual specifies three personalized parameters.

    4.1 Default Date Range (K)
   Formula:
   K = 1 + (N mod 6)
   Calculation:
   K = 1 + (2013 mod 6)
   K = 1 + 3
   K = 4 months
   Implementation: The application automatically displays expenses within the personalized four-month default date range.

4.2 Default Date Selection (D)
Formula:
D = 1 + (N mod 28)
Calculation:
D = 1 + (2013 mod 28)
D = 1 + 25
D = 26 days
Implementation: The date picker is initially set to a date 26 days before the current date. For the initial demonstration on 2 December 2026, this date is 6 November 2026.

4.3 Undo Duration (W)
Formula:
W = 3 + (N mod 6)
Calculation:
W = 3 + (2013 mod 6)
W = 3 + 3
W = 6 seconds


Implementation: After deleting an expense, the application displays a Snackbar containing the message:
Deleted. Undo (6s)
Users can restore the deleted expense within the six-second undo period.
Personalised Parameter Summary
Parameter	Formula	Result	Application Behavior
N	Given matriculation parameter	2013	Student identifier parameter
K	1 + (N mod 6)	4 months	Default date range
D	1 + (N mod 28)	26 days	Default date selection
W	3 + (N mod 6)	6 seconds	Undo duration

5. Application Architecture
   The application follows a structured architecture that separates data management, user interface components and utility functions.
   5.1 Data Layer
   The data layer manages local database operations and access to expense records.
* Expense: Defines the expense database entity.
* ExpenseDao: Provides database access operations.
* AppDatabase: Defines the Room database.
* ExpenseRepository: Provides an abstraction for accessing and managing expense data.
  5.2 User Interface Layer
  The UI layer manages application screens, navigation and user interactions.
* AddEditExpenseScreen.kt: Handles adding and editing expenses.
* ExpenseListScreen.kt: Displays expense records and deletion actions.
* Components.kt: Contains reusable UI components.
* AppNavHost.kt: Manages navigation between application screens.
* ExpenseViewModel.kt: Manages application state, business logic and data-related operations.
* ExpenseUiState: Represents the state displayed by the user interface.
  5.3 Utility Layer
  The utility layer contains reusable functions and personalized configuration.
* Personal.kt: Defines the personalized assignment parameters.
* DateUtils.kt: Handles date conversion, date formatting, date-range calculations and currency formatting.

6. Testing and Verification
   The application underwent functional testing to verify the implementation of the laboratory requirements.
   Test Case	Expected Result	Status
   Default date-range filter	Displays the last four months	Passed
   Default date picker	Displays the date 26 days before today	Passed
   Expense date selection	Saves and displays the selected date	Passed
   Expense editing	Preserves the previously selected date	Passed
   Undo deletion	Restores the deleted expense	Passed
   Undo timeout	Expense remains deleted after six seconds	Passed
   Device rotation	Expense records remain available	Passed
   Application restart	Expense records persist	Passed

7. Project Structure
   The project is organized into the following major packages:
   com.example.expensetracker
   │
   ├── data
   │   ├── AppDatabase
   │   ├── Expense
   │   ├── ExpenseDao
   │   └── ExpenseRepository
   │
   ├── ui
   │   ├── theme
   │   ├── AddEditExpenseScreen.kt
   │   ├── AppNavHost.kt
   │   ├── Components.kt
   │   ├── ExpenseListScreen.kt
   │   ├── ExpenseUiState
   │   ├── ExpenseViewModel.kt
   │   └── ExpenseViewModelFactory
   │
   ├── util
   │   ├── Personal.kt
   │   └── DateUtils.kt
   │
   └── MainActivity.kt

8. Installation and Execution
   To run the application:
* Install Android Studio.
* Clone or download the project repository.
* Open the project in Android Studio.
* Allow Gradle synchronization to complete.
* Connect an Android device or start an emulator.
* Run the application using the Android Studio Run button.

9. Conclusion
   Personal Expense Tracker demonstrates the practical application of modern Android development technologies and software engineering principles.
   Through Kotlin, Jetpack Compose, Room Database, ViewModel and reactive state management, the application provides an organized and reliable approach to personal expense tracking.
   The implementation incorporates the personalized requirements derived from the matriculation number and fulfils the core functional requirements of Lab 2.
# ExpenseTracker

SimpleBank - Android Application Solution

Overview
This is a native Android application built in Kotlin that simulates a basic bank account system.

Technical Approach
1. Data Structure (The BankAccount Class)
I created a dedicated class BankAccount.kt to handle the core data.
i. Encapsulation: The balance variable is private to prevent direct modification from outside the class.
ii. Interface: Interaction is strictly done via public methods: deposit(), withdraw(), and getBalance().

2. Validation Logic
Logic safeguards are implemented directly within the BankAccount class rather than the UI:
i. Withdrawal Check: The withdraw() method returns a Boolean. It first checks if amount > 0 and if balance >= amount. If conditions are not met, the state remains unchanged, and it returns false.
ii. Input Sanitization: The MainActivity ensures strictly numeric inputs are passed to the logic layer.

3. User Interface & Interaction (Main Method)
The MainActivity.kt acts as the controller:
i. State Management: I used distinct View States ("Setup State" vs. "Transaction State") using Android View Visibility to guide the user flow.
ii. Navigation: Added a WelcomeActivity as the entry point to separate the app initialization from the secure transaction area.
iii. Formatting: Used Java's String.format to enforce strict Malaysian Ringgit (RM) formatting for all numerical outputs.

Files Included
1. BankAccount.kt: Core business logic.
2. MainActivity.kt: Logic controller for the dashboard.
3. WelcomeActivity.kt: Entry navigation logic.
4. layout/activity_main.xml: Dashboard UI.
5. layout/activity_welcome.xml: Welcome Screen UI.
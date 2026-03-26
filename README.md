# DevLife OS

**Student Name:** Aryan Kumar Rai  
**Registration Number:** 24BAI10151

> **Your habits, tech expenses, and study algorithms—managed right in the terminal.**

DevLife OS is a unified Command Line Interface (CLI) application built entirely in core Java. It serves as a centralized dashboard designed to help computer science students and developers manage their daily workflows, track micro-expenses, and optimize their learning patterns.

This project was developed as a **Bring Your Own Project (BYOP)** Capstone submission.

---

## Core Features

The system is divided into three heavily optimized modules:

1. **Habit & Streak Tracker**
   * Tracks daily binary goals (e.g., "Pushed to GitHub", "Solved LeetCode").
   * Automatically calculates current streaks and resets them to zero if a 24-hour cycle is missed.

2. **Finance Engine (With Auto-Sorting)**
   * A localized ledger to track API costs, cloud hosting fees, and software subscriptions.
   * Dynamically calculates total expenditure and utilizes custom Java `Comparators` to instantly sort and display expenses from highest to lowest impact.

3. **Spaced-Repetition Study Hub**
   * An algorithmic study planner designed to combat the "Forgetting Curve."
   * Users log complex topics (like algorithmic patterns) and assign a difficulty (Easy, Medium, Hard). The system natively recalculates the optimal future review date and automatically flags topics that are "Due Today" upon boot.

---

## Technical Architecture

DevLife OS is built without external database dependencies or GUI bloat, focusing strictly on core backend logic:
* **Object-Oriented Programming:** Strict encapsulation via model classes (`Habit.java`, `Expense.java`, `StudyTopic.java`).
* **File I/O & Persistence:** A dedicated `DataManager.java` engine parses and serializes data locally to `.csv` files, ensuring state is saved between sessions.
* **Collections Framework:** Dynamic state management using `ArrayLists` and Lambda expressions for on-the-fly sorting.
* **Exception Handling:** Robust `try-catch` blocks ensure the terminal never crashes gracefully handles invalid user input (e.g., typing strings instead of doubles).

---

## Project Structure

To run this application, your directory must be structured as follows:

```text
DevLifeOS/
├── src/
│   ├── Main.java
│   ├── DataManager.java
│   ├── Expense.java
│   ├── Habit.java
│   └── StudyTopic.java
├── data/
│   ├── expenses.csv
│   ├── habits.csv
│   └── study.csv
├── .gitignore
└── README.md
```
*(Note: The `.csv` files in the `data` directory are generated automatically, but the `data` folder itself must exist).*

---

## Installation & Usage

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or higher must be installed on your machine.

### Step-by-Step Setup
1. **Clone the repository:**
   ```bash
   git clone https://github.com/aryankumarrai/DevLifeOS.git
   cd DevLifeOS
   ```

2. **Navigate to the source folder:**
   ```bash
   cd src
   ```

3. **Compile the Java files:**
   ```bash
   javac *.java
   ```

4. **Run the application:**
   ```bash
   java Main
   ```

### Navigation
Once the application boots, simply type the number corresponding to the menu option you wish to access and press `Enter`. Ensure you select **[4] Save & Exit** when you are done to trigger the File I/O serialization and save your data!

---

## Interface Preview


* **Global Summary Dashboard:** ![Dashboard Setup](assets/dashboard.png)

* **Auto-Sorting Finance Ledger:** ![Finance Tracker](assets/financeledger.png)

* **Spaced-Repetition Hub:** ![Study Hub](assets/spacedrepitionhub.png)
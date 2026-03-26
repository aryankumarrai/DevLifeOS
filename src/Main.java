
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Habit> habits;
    private static List<StudyTopic> studyTopics;
    private static List<Expense> expenses; // Uncomment when implemented

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Initialize System by loading data
        System.out.println("Booting DevLife OS...");
        habits = DataManager.loadHabits();
        studyTopics = DataManager.loadStudyTopics();
        expenses = DataManager.loadExpenses();

        boolean running = true;

        while (running) {
            // --- NEW: Global Summary Calculation ---
            int topicsDue = 0;
            for (StudyTopic t : studyTopics) {
                if (t.isDueForReview()) {
                    topicsDue++;
                }
            }
            double totalSpent = 0;
            for (Expense e : expenses) {
                totalSpent += e.getAmount();
            }

            System.out.println("\n==================================");
            System.out.println("       DEVLIFE OS DASHBOARD       ");
            System.out.println("==================================");
            System.out.println(" Active Habits : " + habits.size());
            System.out.println(" Topics Due    : " + topicsDue);
            System.out.println(" Total Spent   : Rs." + String.format("%.2f", totalSpent));
            System.out.println("----------------------------------");
            System.out.println("[1] Habit & Streak Tracker");
            System.out.println("[2] Finance Tracker");
            System.out.println("[3] Spaced-Repetition Hub");
            System.out.println("[4] Save & Exit");
            System.out.print("Select an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        manageHabits(scanner);
                        break;
                    case 2:
                        manageFinance(scanner); // <-- Call the new menu
                        break;
                    case 3:
                        manageStudy(scanner); // <-- Call the new menu
                        break;
                    case 4:
                        System.out.println("Saving data...");
                        DataManager.saveHabits(habits);
                        DataManager.saveStudyTopics(studyTopics);
                        DataManager.saveExpenses(expenses); // <-- Save data here
                        running = false;
                        System.out.println("System shutdown complete. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
        clearScreen();
        StudyTopic testTopic = new StudyTopic("LeetCode 1: Two Sum", "Hard");
        System.out.println("Topic: " + testTopic.getTopicName());
        System.out.println("Next Review: " + testTopic.getNextReviewDate());

        scanner.close();
    }

    // --- MODULE LOGIC ---
    private static void manageHabits(Scanner scanner) {
        System.out.println("\n--- Your Habits ---");
        if (habits.isEmpty()) {
            System.out.println("No habits tracked yet.");
        } else {
            for (int i = 0; i < habits.size(); i++) {
                Habit h = habits.get(i);
                System.out.println((i + 1) + ". " + h.getName() + " | Streak: " + h.getStreak() + " | Last Done: " + h.getLastCompleted());
            }
        }

        System.out.println("\nOptions: [1] Add New Habit  [2] Mark Habit Done  [3] Back");
        System.out.print("Choice: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            System.out.print("Enter habit name: ");
            String name = scanner.nextLine();
            habits.add(new Habit(name, 0, null));
            System.out.println("Habit added!");
        } else if (choice.equals("2")) {
            System.out.print("Enter habit number to mark done: ");
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index >= 0 && index < habits.size()) {
                habits.get(index).markCompleted();
                System.out.println("Great job! Streak updated.");
            } else {
                System.out.println("Invalid habit number.");
            }
        }
    }

    private static void manageStudy(Scanner scanner) {
        System.out.println("\n--- Spaced-Repetition Hub ---");

        // Print topics due for review today
        System.out.println(">> DUE TODAY:");
        boolean hasDue = false;
        for (int i = 0; i < studyTopics.size(); i++) {
            StudyTopic t = studyTopics.get(i);
            if (t.isDueForReview()) {
                System.out.println("   [" + (i + 1) + "] " + t.getTopicName() + " (Last marked: " + t.getDifficulty() + ")");
                hasDue = true;
            }
        }
        if (!hasDue) {
            System.out.println("   All caught up! Nothing due today.");
        }

        System.out.println("\n>> UPCOMING:");
        for (int i = 0; i < studyTopics.size(); i++) {
            StudyTopic t = studyTopics.get(i);
            if (!t.isDueForReview()) {
                System.out.println("   [" + (i + 1) + "] " + t.getTopicName() + " | Due: " + t.getNextReviewDate());
            }
        }

        System.out.println("\nOptions: [1] Log New Problem  [2] Review a Problem  [3] Back");
        System.out.print("Choice: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            System.out.print("Enter problem/topic name (e.g., LeetCode 1: Two Sum): ");
            String name = scanner.nextLine();
            System.out.print("Difficulty (Easy/Medium/Hard): ");
            String diff = scanner.nextLine();
            studyTopics.add(new StudyTopic(name, diff));
            System.out.println("Topic added! Next review automatically scheduled.");
        } else if (choice.equals("2")) {
            System.out.print("Enter the number of the problem you just reviewed: ");
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            if (index >= 0 && index < studyTopics.size()) {
                System.out.print("How was it this time? (Easy/Medium/Hard): ");
                String newDiff = scanner.nextLine();
                studyTopics.get(index).markReviewed(newDiff);
                System.out.println("Review logged! Next date recalculated.");
            } else {
                System.out.println("Invalid number.");
            }
        }
    }

    private static void manageFinance(Scanner scanner) {
        System.out.println("\n--- Finance Tracker ---");

        double totalSpent = 0.0;
        if (expenses.isEmpty()) {
            System.out.println("No expenses logged yet.");
        } else {
            // Sorts expenses from highest amount to lowest amount
            expenses.sort((e1, e2) -> Double.compare(e2.getAmount(), e1.getAmount()));
            System.out.println(String.format("%-20s %-10s %-15s", "ITEM", "AMOUNT", "CATEGORY"));
            System.out.println("------------------------------------------------");
            for (int i = 0; i < expenses.size(); i++) {
                Expense e = expenses.get(i);
                totalSpent += e.getAmount();
                // Formats the output into neat columns
                System.out.println(String.format("%-20s Rs.%-9.2f %-15s", (i + 1) + ". " + e.getName(), e.getAmount(), e.getCategory()));
            }
            System.out.println("------------------------------------------------");
            System.out.println("TOTAL SPENT: Rs." + String.format("%.2f", totalSpent));
        }

        // ... previous finance printing logic remains the same ...
        // --- NEW: Added Delete Option ---
        System.out.println("\nOptions: [1] Log New Expense  [2] Delete Expense  [3] Back");
        System.out.print("Choice: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            // ... your existing add expense logic ...
            System.out.print("Enter expense name (e.g., Gemini API, Coffee): ");
            String name = scanner.nextLine();

            double amount = 0.0;
            boolean validAmount = false;
            while (!validAmount) {
                System.out.print("Enter amount (Rs.): ");
                try {
                    amount = Double.parseDouble(scanner.nextLine());
                    validAmount = true;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number (e.g., 15.50).");
                }
            }

            System.out.print("Enter category (e.g., Food, Tech, Subs): ");
            String category = scanner.nextLine();

            expenses.add(new Expense(name, amount, category));
            System.out.println("Expense logged successfully!");

        } else if (choice.equals("2")) {
            // --- NEW: Delete Logic ---
            if (expenses.isEmpty()) {
                System.out.println("Nothing to delete!");
                return;
            }
            System.out.print("Enter the item number to delete: ");
            try {
                int index = Integer.parseInt(scanner.nextLine()) - 1;
                if (index >= 0 && index < expenses.size()) {
                    String removedName = expenses.get(index).getName();
                    expenses.remove(index);
                    System.out.println("Deleted: " + removedName);
                } else {
                    System.out.println("Invalid item number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Add this helper method to the bottom of Main.java
    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}

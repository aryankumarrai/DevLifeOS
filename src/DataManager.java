
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private static final String HABITS_FILE = "../data/habits.csv";

    // --- READ FROM FILE ---
    public static List<Habit> loadHabits() {
        List<Habit> habits = new ArrayList<>();
        File file = new File(HABITS_FILE);

        if (!file.exists()) {
            return habits; // Return empty list if no file
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0];
                    int streak = Integer.parseInt(parts[1]);
                    LocalDate date = parts[2].equals("null") ? null : LocalDate.parse(parts[2]);
                    habits.add(new Habit(name, streak, date));
                }
            }
        } catch (IOException | java.time.format.DateTimeParseException e) {
            System.out.println("Error loading habits: " + e.getMessage());
        }
        return habits;
    }

    // --- WRITE TO FILE ---
    public static void saveHabits(List<Habit> habits) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(HABITS_FILE))) {
            for (Habit habit : habits) {
                bw.write(habit.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving habits: " + e.getMessage());
        }
    }

    // Add this to the top of DataManager, right under HABITS_FILE
    private static final String STUDY_FILE = "../data/study.csv";

    // Add this near the top with your other file paths
    private static final String EXPENSE_FILE = "../data/expenses.csv";

    // --- READ EXPENSES ---
    public static List<Expense> loadExpenses() {
        List<Expense> expenses = new ArrayList<>();
        File file = new File(EXPENSE_FILE);

        if (!file.exists()) {
            return expenses;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    String category = parts[2];
                    expenses.add(new Expense(name, amount, category));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }
        return expenses;
    }

    // --- WRITE EXPENSES ---
    public static void saveExpenses(List<Expense> expenses) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(EXPENSE_FILE))) {
            for (Expense expense : expenses) {
                bw.write(expense.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    // --- READ STUDY TOPICS ---
    public static List<StudyTopic> loadStudyTopics() {
        List<StudyTopic> topics = new ArrayList<>();
        File file = new File(STUDY_FILE);
        
        if (!file.exists()) return topics;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String name = parts[0];
                    String diff = parts[1];
                    LocalDate last = LocalDate.parse(parts[2]);
                    LocalDate next = LocalDate.parse(parts[3]);
                    topics.add(new StudyTopic(name, diff, last, next));
                }
            }
        } catch (IOException | java.time.format.DateTimeParseException e) {
            System.out.println("Error loading study topics: " + e.getMessage());
        }
        return topics;
    }

    // --- WRITE STUDY TOPICS ---
    public static void saveStudyTopics(List<StudyTopic> topics) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(STUDY_FILE))) {
            for (StudyTopic topic : topics) {
                bw.write(topic.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving study topics: " + e.getMessage());
        }
    }
}

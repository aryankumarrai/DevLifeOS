
import java.time.LocalDate;

public class Habit {

    private String name;
    private int streak;
    private LocalDate lastCompleted;

    public Habit(String name, int streak, LocalDate lastCompleted) {
        this.name = name;
        this.streak = streak;
        this.lastCompleted = lastCompleted;
    }

    public String getName() {
        return name;
    }

    public int getStreak() {
        return streak;
    }

    public LocalDate getLastCompleted() {
        return lastCompleted;
    }

    public void markCompleted() {
        LocalDate today = LocalDate.now();
        if (lastCompleted == null || lastCompleted.isBefore(today.minusDays(1))) {
            streak = 1; // Streak broken, reset to 1
        } else if (lastCompleted.equals(today.minusDays(1))) {
            streak++; // Streak continues
        }
        // If it equals today, they already did it, streak stays the same
        lastCompleted = today;
    }

    // Used for saving to CSV
    public String toCSV() {
        return name + "," + streak + "," + (lastCompleted != null ? lastCompleted.toString() : "null");
    }
}

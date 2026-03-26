
import java.time.LocalDate;

public class StudyTopic {

    private String topicName;
    private String difficulty; // Expected inputs: "Easy", "Medium", "Hard"
    private LocalDate lastReviewed;
    private LocalDate nextReviewDate;

    // Constructor for loading existing data from the CSV
    public StudyTopic(String topicName, String difficulty, LocalDate lastReviewed, LocalDate nextReviewDate) {
        this.topicName = topicName;
        this.difficulty = difficulty;
        this.lastReviewed = lastReviewed;
        this.nextReviewDate = nextReviewDate;
    }

    // Overloaded Constructor for adding a brand NEW topic
    public StudyTopic(String topicName, String difficulty) {
        this.topicName = topicName;
        this.difficulty = difficulty;
        this.lastReviewed = LocalDate.now();
        this.nextReviewDate = calculateNextReview(this.lastReviewed, this.difficulty);
    }

    // Getters
    public String getTopicName() {
        return topicName;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public LocalDate getLastReviewed() {
        return lastReviewed;
    }

    public LocalDate getNextReviewDate() {
        return nextReviewDate;
    }

    // Marks the topic as reviewed today and recalculates the next review date
    public void markReviewed(String newDifficulty) {
        this.difficulty = newDifficulty; // Update difficulty in case it got easier or harder
        this.lastReviewed = LocalDate.now();
        this.nextReviewDate = calculateNextReview(this.lastReviewed, this.difficulty);
    }

    // The Core Logic: Spaced Repetition Algorithm
    private LocalDate calculateNextReview(LocalDate baseDate, String diff) {
        switch (diff.toLowerCase()) {
            case "hard":
                return baseDate.plusDays(1); // Review tomorrow
            case "medium":
                return baseDate.plusDays(3); // Review in 3 days
            case "easy":
                return baseDate.plusDays(7); // Review in a week
            default:
                return baseDate.plusDays(1); // Failsafe
        }
    }

    // Helper method to check if the topic needs to be reviewed today
    public boolean isDueForReview() {
        LocalDate today = LocalDate.now();
        // True if the next review date is today OR in the past
        return !nextReviewDate.isAfter(today);
    }

    // Formats the object data into a single string for saving to study.csv
    public String toCSV() {
        return topicName + "," + difficulty + "," + lastReviewed.toString() + "," + nextReviewDate.toString();
    }
}

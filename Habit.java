package habittracker;

public class Habit {
    private int habitId;
    private String name;
    private String frequency;
    private int streakCount;
    private boolean isCompletedToday;

    public Habit(int habitId, String name, String frequency) {
        this.habitId = habitId;
        this.name = name;
        this.frequency = frequency;
        this.streakCount = 0;
        this.isCompletedToday = false;
    }

    public void markCompleted() {
        if (!isCompletedToday) {
            isCompletedToday = true;
            streakCount++;
            System.out.println("Habit '" + name + "' marked as complete! Current streak: " + streakCount);
        } else {
            System.out.println("Habit '" + name + "' was already completed today.");
        }
    }

    public void resetDailyStatus() {
        this.isCompletedToday = false;
    }

    public String getName() { return name; }
    public int getStreakCount() { return streakCount; }
}
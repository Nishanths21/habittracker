package habittracker;
import java.util.ArrayList;
import java.util.List;

public class User {
    private int userId;
    private String username;
    private int points;
    private List<Habit> habits;

    public User(int userId, String username) {
        this.userId = userId;
        this.username = username;
        this.points = 0;
        this.habits = new ArrayList<>();
    }

    public void addHabit(Habit habit) {
        habits.add(habit);
        System.out.println("Habit '" + habit.getName() + "' added for user " + username);
    }

    public void completeHabit(Habit habit) {
        habit.markCompleted();
        this.points += 10; // Award points for completion
        System.out.println(username + " earned 10 points! Total points: " + points);
    }
}
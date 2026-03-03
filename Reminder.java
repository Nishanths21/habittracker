package habittracker;

public class Reminder {
    private int reminderId;
    private String scheduledTime;
    private String frequency;
    private String message;
    private boolean isEnabled;

    public Reminder(int reminderId, String scheduledTime, String frequency, String message) {
        this.reminderId = reminderId;
        this.scheduledTime = scheduledTime;
        this.frequency = frequency;
        this.message = message;
        this.isEnabled = true; // Enabled by default
    }

    // Encapsulated business logic
    public void send() {
        if (isEnabled) {
            System.out.println("🔔 Reminder [" + scheduledTime + " | " + frequency + "]: " + message);
        } else {
            System.out.println("Reminder is currently disabled.");
        }
    }

    public void updateSchedule(String newTime, String newFrequency) {
        this.scheduledTime = newTime;
        this.frequency = newFrequency;
        System.out.println("Reminder schedule updated. New timing: " + frequency + " at " + scheduledTime);
    }

    // Getters and Setters
    public void setEnabled(boolean enabled) {
        this.isEnabled = enabled;
        System.out.println("Reminder status changed to: " + (enabled ? "Enabled" : "Disabled"));
    }

    public int getReminderId() { return reminderId; }
    public String getScheduledTime() { return scheduledTime; }
    public String getFrequency() { return frequency; }
    public String getMessage() { return message; }
    public boolean isEnabled() { return isEnabled; }
}
package habittracker;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Welcome to the Healthy Habit Tracker ===\n");

        // 1. Initialize User Profiles
        User jordan = new User(1, "Jordan");
        System.out.println("User profile created for: Jordan\n");

        // 2. Setup Habits (Habit Tracking)
        Habit waterHabit = new Habit(101, "Drink 2L Water", "DAILY");
        Habit meditateHabit = new Habit(102, "10 mins Meditation", "DAILY");
        
        jordan.addHabit(waterHabit);
        jordan.addHabit(meditateHabit);
        System.out.println();

        // 3. Setup Reminders (Reminder Notifications)
        Reminder waterReminder = new Reminder(1, "08:00 AM", "DAILY", "Don't forget to stay hydrated!");
        Reminder meditateReminder = new Reminder(2, "08:00 PM", "DAILY", "Time to clear your mind.");

        // 4. Setup Community Group (Community and Social Features)
        CommunityGroup wellnessGroup = new CommunityGroup(1, "Mind & Body Wellness", "Health");
        wellnessGroup.addMember("Jordan");
        wellnessGroup.addMember("Alex"); // Adding another mock user to the group
        System.out.println();

        // --- SIMULATING A DAY'S ACTIVITY ---
        System.out.println("=== Simulating Daily Activity ===");
        
        // Morning Routine
        waterReminder.send();
        jordan.completeHabit(waterHabit); // Awards points internally (Gamification)
        
        // Evening Routine
        meditateReminder.send();
        jordan.completeHabit(meditateHabit);
        System.out.println();

        // 5. Social Sharing (Accountability and Motivation)
        System.out.println("=== Community Interaction ===");
        if (waterHabit.getStreakCount() > 0) {
            wellnessGroup.shareAchievement("Jordan", "Completed all daily habits! 🌟");
        }
        
        System.out.println("\n=== Group Roster ===");
        wellnessGroup.displayMembers();
    }
}
package habittracker;

import java.util.ArrayList;
import java.util.List;

public class CommunityGroup {
    private int groupId;
    private String groupName;
    private String topic;
    private List<String> members; // Storing usernames for simplicity

    public CommunityGroup(int groupId, String groupName, String topic) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.topic = topic;
        this.members = new ArrayList<>();
    }

    // Encapsulated business logic
    public void addMember(String username) {
        if (!members.contains(username)) {
            members.add(username);
            System.out.println("👋 " + username + " joined the community: '" + groupName + "'");
        } else {
            System.out.println(username + " is already a member of this group.");
        }
    }

    public void shareAchievement(String username, String milestone) {
        if (members.contains(username)) {
            System.out.println("🌟 [" + groupName + " Community] " + username + " celebrated: " + milestone);
        } else {
            System.out.println("Error: " + username + " must join the group before sharing achievements.");
        }
    }

    public void displayMembers() {
        System.out.println("Active members in '" + groupName + "': " + String.join(", ", members));
    }

    // Getters
    public int getGroupId() { return groupId; }
    public String getGroupName() { return groupName; }
    public String getTopic() { return topic; }
}
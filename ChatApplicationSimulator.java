import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

class User {
    private String username;
    private boolean isOnline;

    public User(String username) {
        this.username = username;
        this.isOnline = false;
    }

    public void goOnline() {
        isOnline = true;
        System.out.println(username + " is now ONLINE");
    }

    public void goOffline() {
        isOnline = false;
        System.out.println(username + " is now OFFLINE");
    }

    public String getUsername() {
        return username;
    }

    public boolean isOnline() {
        return isOnline;
    }
}

class Message {
    private User sender;
    private String content;
    private String timestamp;

    public Message(User sender, String content) {
        this.sender = sender;
        this.content = content;
        this.timestamp = generateTimestamp();
    }


    private String generateTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");
        return LocalDateTime.now().format(formatter);
    }

    public void displayMessage() {
        System.out.println("[" + timestamp + "] " + sender.getUsername() + ": " + content);
    }
}

class ChatRoom {
    private String roomName;
    private Message[] messages;
    private int messageCount;

    public ChatRoom(String roomName, int capacity) {
        this.roomName = roomName;
        this.messages = new Message[capacity];
        this.messageCount = 0;
    }

    public void sendMessage(User user, String text) {
        if (!user.isOnline()) {
            System.out.println(user.getUsername() + " is OFFLINE. Cannot send message.");
            return;
        }

        if (messageCount < messages.length) {
            messages[messageCount++] = new Message(user, text);
        } else {
            System.out.println("Chat room is full!");
        }
    }

    public void displayChatHistory() {
        System.out.println("\n===== CHAT HISTORY (" + roomName + ") =====");
        for (int i = 0; i < messageCount; i++) {
            messages[i].displayMessage();
        }
    }
}

public class ChatApplicationSimulator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter number of users: ");
        int n = sc.nextInt();
        sc.nextLine();

        User[] users = new User[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter username " + (i + 1) + ": ");
            users[i] = new User(sc.nextLine());
        }

        ChatRoom chatRoom = new ChatRoom("General Room", 50);

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Go Online");
            System.out.println("2. Go Offline");
            System.out.println("3. Send Message");
            System.out.println("4. Show Chat History");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter username: ");
                    String onlineUser = sc.nextLine();
                    for (User u : users) {
                        if (u.getUsername().equals(onlineUser)) {
                            u.goOnline();
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String offlineUser = sc.nextLine();
                    for (User u : users) {
                        if (u.getUsername().equals(offlineUser)) {
                            u.goOffline();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter username: ");
                    String senderName = sc.nextLine();

                    User sender = null;
                    for (User u : users) {
                        if (u.getUsername().equals(senderName)) {
                            sender = u;
                        }
                    }

                    if (sender == null) {
                        System.out.println("User not found!");
                        break;
                    }

                    System.out.print("Enter message: ");
                    String msg = sc.nextLine();

                    chatRoom.sendMessage(sender, msg);
                    break;

                case 4:
                    chatRoom.displayChatHistory();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
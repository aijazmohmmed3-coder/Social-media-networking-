import java.util.*;

class User {
    String username, fullName, city;
    int age;

    User(String username, String fullName, int age, String city) {
        this.username = username;
        this.fullName = fullName;
        this.age = age;
        this.city = city;
    }
}

class Post {
    static int counter = 1000;
    int postId;
    String author, content;
    HashSet<String> likes = new HashSet<>();
    ArrayList<String> comments = new ArrayList<>();

    Post(String author, String content) {
        this.postId = ++counter;
        this.author = author;
        this.content = content;
    }
}

public class SocialMediaNetwork {
    static HashMap<String, User> users = new HashMap<>();
    static HashMap<String, HashSet<String>> friends = new HashMap<>();
    static HashMap<String, LinkedList<String>> requests = new HashMap<>();
    static ArrayList<Post> posts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static String currentUser = null;

    static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = sc.nextLine().trim();
            if (!text.isEmpty()) return text;
            System.out.println("This field cannot be empty.");
        }
    }

    static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static void register() {
        String uname = readText("Enter Username: ");
        if (users.containsKey(uname)) {
            System.out.println("Username already exists. Try another one.");
            return;
        }
        String name = readText("Enter Full Name: ");
        int age = readInt("Enter Age: ");
        String city = readText("Enter City: ");

        users.put(uname, new User(uname, name, age, city));
        friends.put(uname, new HashSet<>());
        requests.put(uname, new LinkedList<>());
        System.out.println("Registration successful for " + name + "!");
    }

    static void login() {
        String uname = readText("Enter Username: ");
        if (users.containsKey(uname)) {
            currentUser = uname;
            System.out.println("Welcome back, " + users.get(uname).fullName + "!");
        } else {
            System.out.println("User not found. Please register first.");
        }
    }

    static void sendRequest() {
        String target = readText("Enter username to add as friend: ");
        if (!users.containsKey(target)) {
            System.out.println("No such user exists.");
        } else if (target.equals(currentUser)) {
            System.out.println("You cannot send a request to yourself.");
        } else if (friends.get(currentUser).contains(target)) {
            System.out.println(target + " is already your friend.");
        } else if (requests.get(target).contains(currentUser)) {
            System.out.println("Friend request already sent.");
        } else if (requests.get(currentUser).contains(target)) {
            System.out.println(target + " already sent you a request. Check View Friend Requests.");
        } else {
            requests.get(target).add(currentUser);
            System.out.println("Friend request sent to " + target + ".");
        }
    }

    static void viewRequests() {
        LinkedList<String> pending = requests.get(currentUser);
        if (pending.isEmpty()) {
            System.out.println("No pending friend requests.");
            return;
        }
        Iterator<String> it = pending.iterator();
        while (it.hasNext()) {
            String sender = it.next();
            String choice = readText("Request from " + sender + " - Accept? (y/n): ");
            if (choice.equalsIgnoreCase("y")) {
                friends.get(currentUser).add(sender);
                friends.get(sender).add(currentUser);
                System.out.println("You are now friends with " + sender + ".");
            } else if (choice.equalsIgnoreCase("n")) {
                System.out.println("Request from " + sender + " rejected.");
            } else {
                System.out.println("Skipped. The request is still pending.");
                continue;
            }
            it.remove();
        }
    }

    static void createPost() {
        posts.add(new Post(currentUser, readText("Write your post: ")));
        System.out.println("Post published with ID " + Post.counter + ".");
    }

    static boolean canSee(Post p) {
        return p.author.equals(currentUser) || friends.get(currentUser).contains(p.author);
    }

    static void viewFeed() {
        System.out.println("\n========== NEWS FEED ==========");
        boolean empty = true;
        for (int i = posts.size() - 1; i >= 0; i--) {
            Post p = posts.get(i);
            if (!canSee(p)) continue;
            empty = false;
            System.out.println("Post ID  : " + p.postId);
            System.out.println("Posted by: " + users.get(p.author).fullName);
            System.out.println("Content  : " + p.content);
            System.out.println("Likes: " + p.likes.size() + "  Comments: " + p.comments.size());
            for (String c : p.comments) System.out.println("  > " + c);
            System.out.println("-------------------------------");
        }
        if (empty) System.out.println("Your feed is empty. Add friends or create a post.");
    }

    static void likeOrComment() {
        int id = readInt("Enter Post ID: ");
        for (Post p : posts) {
            if (p.postId != id || !canSee(p)) continue;
            int choice = readInt("1. Like/Unlike  2. Comment -> Enter choice: ");
            if (choice == 1) {
                if (p.likes.add(currentUser)) {
                    System.out.println("You liked this post.");
                } else {
                    p.likes.remove(currentUser);
                    System.out.println("Like removed.");
                }
                System.out.println("Total likes: " + p.likes.size());
            } else if (choice == 2) {
                p.comments.add(currentUser + ": " + readText("Enter your comment: "));
                System.out.println("Comment added.");
            } else {
                System.out.println("Invalid choice.");
            }
            return;
        }
        System.out.println("Post not found.");
    }

    static void viewFriends() {
        HashSet<String> list = friends.get(currentUser);
        if (list.isEmpty()) {
            System.out.println("You have no friends yet.");
            return;
        }
        System.out.println("\n--------- FRIEND LIST ---------");
        int i = 1;
        for (String f : list) {
            System.out.println(i++ + ". " + users.get(f).fullName + " (@" + f + ")");
        }
        System.out.println("Total friends: " + list.size());
    }

    static void viewProfile() {
        User u = users.get(currentUser);
        System.out.println("\n---------- PROFILE ----------");
        System.out.println("Username: " + u.username);
        System.out.println("Name    : " + u.fullName);
        System.out.println("Age     : " + u.age);
        System.out.println("City    : " + u.city);
        System.out.println("Friends : " + friends.get(currentUser).size());
    }

    static void mainMenu() {
        int choice;
        do {
            System.out.println("\n========= MAIN MENU =========");
            System.out.println("1. Add Friend\n2. View Friend Requests\n3. Create Post\n4. View News Feed");
            System.out.println("5. Like / Comment on Post\n6. View Friends\n7. View Profile\n8. Logout");
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: sendRequest(); break;
                case 2: viewRequests(); break;
                case 3: createPost(); break;
                case 4: viewFeed(); break;
                case 5: likeOrComment(); break;
                case 6: viewFriends(); break;
                case 7: viewProfile(); break;
                case 8: System.out.println("Logged out successfully."); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 8);
        currentUser = null;
    }

    public static void main(String[] args) {
        System.out.println("*** SOCIAL MEDIA NETWORK USING JAVA COLLECTION FRAMEWORK ***");
        int option;
        do {
            System.out.println("\n----- WELCOME -----\n1. Register\n2. Login\n3. Exit");
            option = readInt("Enter your choice: ");
            switch (option) {
                case 1: register(); break;
                case 2:
                    login();
                    if (currentUser != null) mainMenu();
                    break;
                case 3: System.out.println("Thank you for using the application!"); break;
                default: System.out.println("Invalid option.");
            }
        } while (option != 3);
    }
}

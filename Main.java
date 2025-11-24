import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static User user;
    static ArrayList<Task> tasks = new ArrayList<>();
    static int counter = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n1. Create/Update Profile");
            System.out.println("2. Add Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Mark Task Done");
            System.out.println("5. Exit");

            System.out.print("Choose: ");
            choice = readInt(sc);

            if (choice == 1) {
                createProfile(sc);
            } 
            else if (choice == 2) {
                addTask(sc);
            } 
            else if (choice == 3) {
                viewTasks();
            } 
            else if (choice == 4) {
                markTask(sc);
            } 
            else if (choice == 5) {
                break;
            }
        }
    }

    static void createProfile(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Course: ");
        String course = sc.nextLine();

        if (user == null) {
            user = new User(name, course);
        } else {
            user.setName(name);
            user.setCourse(course);
        }

        System.out.println("Profile Saved");
        System.out.println(user);
    }

    static void addTask(Scanner sc) {
        System.out.print("Task title: ");
        String title = sc.nextLine();

        LocalDate date = null;
        while (date == null) {
            System.out.print("Due date (YYYY-MM-DD): ");
            try {
                date = LocalDate.parse(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid date");
            }
        }

        Task t = new Task(counter++, title, date);
        tasks.add(t);
        System.out.println("Added task " + t.getId());
    }

    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks");
            return;
        }

        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    static void markTask(Scanner sc) {
        System.out.print("Enter task ID: ");
        int id = readInt(sc);

        for (Task t : tasks) {
            if (t.getId() == id) {
                t.markDone();
                System.out.println("Marked as done");
                return;
            }
        }

        System.out.println("Task not found");
    }

    static int readInt(Scanner sc) {
        while (true) {
            String s = sc.nextLine();
            try {
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.print("Enter a number: ");
            }
        }
    }
}

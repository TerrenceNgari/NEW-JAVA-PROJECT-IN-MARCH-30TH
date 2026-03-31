import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class March30TaskManager {
    private final List<String> tasks = new ArrayList<>();

    public static void main(String[] args) {
        new March30TaskManager().run();
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            printMenu();
            System.out.print("Select option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> listTasks();
                case "2" -> addTask(scanner);
                case "3" -> removeTask(scanner);
                case "4" -> { System.out.println("Goodbye!"); scanner.close(); return; }
                default -> System.out.println("Invalid choice. Try again.");
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("=== March 30 Task Manager ===");
        System.out.println("1) List tasks");
        System.out.println("2) Add task");
        System.out.println("3) Remove task");
        System.out.println("4) Exit");
    }

    private void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet. Add one!");
            return;
        }
        System.out.println("Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, tasks.get(i));
        }
    }

    private void addTask(Scanner scanner) {
        System.out.print("Enter task description: ");
        String task = scanner.nextLine().trim();
        if (task.isEmpty()) {
            System.out.println("Task cannot be empty.");
            return;
        }
        tasks.add(task);
        System.out.println("Task added.");
    }

    private void removeTask(Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to remove.");
            return;
        }
        listTasks();
        System.out.print("Enter task number to remove: ");
        String line = scanner.nextLine().trim();
        try {
            int index = Integer.parseInt(line) - 1;
            if (index < 0 || index >= tasks.size()) {
                System.out.println("Invalid task number.");
                return;
            }
            System.out.println("Removed: " + tasks.remove(index));
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class TaskConsole {
    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final Scanner scanner;
    private final TaskService taskService;

    public TaskConsole(Scanner scanner, TaskService taskService) {
        this.scanner = scanner;
        this.taskService = taskService;
    }

    public void start() {
        String userInput = "";

        while (!"quit".equals(userInput)) {
            printMenu();
            userInput = scanner.nextLine().trim().toLowerCase();

            try {
                handleUserInput(userInput);
            } catch (TaskAppException exception) {
                System.out.println("Error: " + exception.getMessage());
            } catch (Exception exception) {
                System.out.println("Unexpected error: " + exception.getMessage());
            }

            System.out.println();
        }
    }

    private void handleUserInput(String userInput) throws TaskAppException {
        switch (userInput) {
            case "add":
                addTask();
                break;
            case "show":
                showTasks();
                break;
            case "update":
                updateTask();
                break;
            case "delete":
                deleteTask();
                break;
            case "complete":
                completeTask();
                break;
            case "quit":
                System.out.println("Thanks for using our task app.");
                break;
            default:
                System.out.println("Invalid input. Please try again.");
        }
    }

    private void printMenu() {
        System.out.println("Enter \"add\" to add task");
        System.out.println("Enter \"show\" to show tasks");
        System.out.println("Enter \"update\" to update task");
        System.out.println("Enter \"delete\" to delete task");
        System.out.println("Enter \"complete\" to mark task as completed");
        System.out.println("Enter \"quit\" to quit application");
        System.out.print("Your choice: ");
    }

    private void addTask() throws TaskAppException {
        System.out.println("Adding task...");
        String title = readRequiredText("Enter task title: ");
        String description = readRequiredText("Enter task description: ");
        Priority priority = readPriority();
        LocalDateTime dueDate = readOptionalDueDate();

        Task task = taskService.addTask(title, description, priority, dueDate);
        System.out.println("Task added successfully with ID: " + task.getId());
    }

    private void showTasks() {
        System.out.println("Showing tasks...");
        List<Task> tasks = taskService.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }

        System.out.println("All tasks printed successfully.");
    }

    private void updateTask() throws TaskAppException {
        System.out.println("Updating task...");
        int taskId = readInt("Enter task ID which you want to update: ");
        String title = readRequiredText("Enter new task title: ");
        String description = readRequiredText("Enter new task description: ");
        Priority priority = readPriority();
        LocalDateTime dueDate = readOptionalDueDate();

        taskService.updateTask(taskId, title, description, priority, dueDate);
        System.out.println("Task updated successfully.");
    }

    private void deleteTask() throws TaskAppException {
        System.out.println("Deleting task...");
        int taskId = readInt("Enter task ID which you want to delete: ");
        taskService.deleteTask(taskId);
        System.out.println("Task deleted successfully.");
    }

    private void completeTask() throws TaskAppException {
        System.out.println("Completing task...");
        int taskId = readInt("Enter task ID which you want to complete: ");
        taskService.markTaskCompleted(taskId);
        System.out.println("Task marked as completed successfully.");
    }

    private String readRequiredText(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Error: This field cannot be empty.");
        }
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }

    private Priority readPriority() {
        while (true) {
            System.out.print("Enter priority (LOW, MEDIUM, HIGH): ");
            String input = scanner.nextLine().trim().toUpperCase();

            try {
                return Priority.valueOf(input);
            } catch (IllegalArgumentException exception) {
                System.out.println("Error: Priority must be LOW, MEDIUM, or HIGH.");
            }
        }
    }

    private LocalDateTime readOptionalDueDate() {
        while (true) {
            System.out.print("Enter due date (yyyy-MM-dd HH:mm) or leave blank: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                return null;
            }

            try {
                return LocalDateTime.parse(input, DATE_TIME_FORMATTER);
            } catch (DateTimeParseException exception) {
                System.out.println("Error: Date must be in yyyy-MM-dd HH:mm format.");
            }
        }
    }
}

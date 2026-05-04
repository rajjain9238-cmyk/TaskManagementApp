import java.util.Scanner;

public class TaskApp {
    public static void main(String[] args) {
        TaskRepository taskRepository = new InMemoryTaskRepository(); // DMD
        TaskService taskService = new TaskService(taskRepository);

        try (Scanner scanner = new Scanner(System.in)) {
            TaskConsole taskConsole = new TaskConsole(scanner, taskService);
            taskConsole.start();
        }
    }
}

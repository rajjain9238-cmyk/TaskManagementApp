import java.time.LocalDateTime;
import java.util.List;

public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task addTask(String title, String description, Priority priority, LocalDateTime dueDate)
            throws InvalidTaskDataException {
        validateTaskData(title, description, priority);
        int taskId = taskRepository.getNextId();
        Task task = new Task(taskId, title, description, priority, dueDate);
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void updateTask(int taskId, String title, String description, Priority priority, LocalDateTime dueDate)
            throws TaskAppException {
        validateTaskId(taskId);
        validateTaskData(title, description, priority);

        Task task = taskRepository.findById(taskId);// repo se task nikala
        task.setTitle(title);
        task.setDescription(description);
        task.setPriority(priority);
        task.setDueDate(dueDate);
        taskRepository.save(task);
    }

    public void deleteTask(int taskId) throws TaskAppException {
        validateTaskId(taskId);
        taskRepository.deleteById(taskId);
    }

    public void markTaskCompleted(int taskId) throws TaskAppException {
        validateTaskId(taskId);

        Task task = taskRepository.findById(taskId);
        task.setStatus(TaskStatus.COMPLETED);
        taskRepository.save(task);
    }

    private void validateTaskId(int taskId) throws InvalidTaskDataException {
        if (taskId <= 0) {
            throw new InvalidTaskDataException("Task ID must be greater than 0.");
        }
    }

    private void validateTaskData(String title, String description, Priority priority)
            throws InvalidTaskDataException {
        if (isBlank(title)) {
            throw new InvalidTaskDataException("Task title cannot be empty.");
        }

        if (isBlank(description)) {
            throw new InvalidTaskDataException("Task description cannot be empty.");
        }

        if (priority == null) {
            throw new InvalidTaskDataException("Task priority is required.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
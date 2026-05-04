import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InMemoryTaskRepository implements TaskRepository {
    private final Map<Integer, Task> tasks;
    private int nextId;

    public InMemoryTaskRepository() {
        this.tasks = new LinkedHashMap<>();
        this.nextId = 1;
    }

    @Override
    public Task save(Task task) {
        tasks.put(task.getId(), task);
        return task;
    }

    @Override
    public Task findById(int taskId) throws TaskNotFoundException {
        Task task = tasks.get(taskId);

        if (task == null) {
            throw new TaskNotFoundException("Task not found with ID: " + taskId);
        }

        return task;
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public void deleteById(int taskId) throws TaskNotFoundException {
        findById(taskId);
        tasks.remove(taskId);
    }

    @Override
    public int getNextId() {
        return nextId++;
    }
}

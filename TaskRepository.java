import java.util.List;

public interface TaskRepository {
    Task save(Task task);

    Task findById(int taskId) throws TaskNotFoundException;

    List<Task> findAll();

    void deleteById(int taskId) throws TaskNotFoundException;

    int getNextId();
}

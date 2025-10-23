import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    /**
     * Create a new task.
     * 
     * @param task The task to be created.
     * @return The created task.
     */
    @Transactional
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    /**
     * Retrieve all tasks.
     * 
     * @return A list of all tasks.
     */
    @Transactional(readOnly = true)
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Find a task by its ID.
     * 
     * @param taskId The ID of the task to find.
     * @return The task if found, otherwise null.
     */
    @Transactional(readOnly = true)
    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId).orElse(null);
    }

    /**
     * Update an existing task.
     * 
     * @param taskId The ID of the task to update.
     * @param updatedTask The details to update.
     * @return The updated task.
     */
    @Transactional
    public Task updateTask(Long taskId, Task updatedTask) {
        return taskRepository.findById(taskId)
                .map(task -> {
                    task.setTitle(updatedTask.getTitle());
                    task.setDescription(updatedTask.getDescription());
                    task.setDueDate(updatedTask.getDueDate());
                    return taskRepository.save(task);
                }).orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
    }

    /**
     * Delete a task by its ID.
     * 
     * @param taskId The ID of the task to delete.
     */
    @Transactional
    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }
}
package com.taskmanager.service;

import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.exception.ValidationException;
import com.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private static final List<String> VALID_STATUSES = Arrays.asList("Pending", "In Progress", "Completed");

    private final TaskRepository taskRepository;
    private final UserService userService;

    public Task createTask(Task task) {
        validateTask(task);
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    public Task updateTask(Long id, Task taskDetails) {
        Task task = getTaskById(id);
        validateTask(taskDetails);

        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setStatus(taskDetails.getStatus());
        task.setAssignedTo(taskDetails.getAssignedTo());

        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    private void validateTask(Task task) {
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new ValidationException("Title is mandatory");
        }

        if (task.getAssignedTo() == null || task.getAssignedTo().getId() == null) {
            throw new ValidationException("Assigned To is mandatory");
        }

        // Verify that the assigned user exists
        userService.getUserById(task.getAssignedTo().getId());

        if (task.getStatus() != null && !VALID_STATUSES.contains(task.getStatus())) {
            throw new ValidationException("Status must be one of: " + VALID_STATUSES);
        }
    }
}
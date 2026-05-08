package com.laxmipathy.taskmanager.service;

import com.laxmipathy.taskmanager.model.Task;
import com.laxmipathy.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getTasks() {
        return repository.findAll();
    }

    public Task createTask(Task task) {
        return repository.save(task);
    }

    public String deleteTask(Long id) {

        repository.deleteById(id);

        return "Task deleted successfully";
    }

    public Task updateTask(Long id, Task updatedTask) {

        Task task = repository.findById(id).orElse(null);

        if (task != null) {

            task.setTitle(updatedTask.getTitle());
            task.setCompleted(updatedTask.isCompleted());

            return repository.save(task);
        }

        return null;
    }
}

package com.taskapi.demo.service;

import com.taskapi.demo.model.Task;
import com.taskapi.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Task changeTask(Task task, Long id) {
        Optional<Task> existingTask = taskRepository.findById(id);

        if (existingTask.isPresent()) {
            Task taskToUpdate = existingTask.get();
            taskToUpdate.setTitle(task.getTitle());
            taskToUpdate.setCompleted(task.isCompleted());
            return taskRepository.save(taskToUpdate);
        }
        throw new RuntimeException("task not found");
    }

    public Task changePartialTask(Task task, Long id) {
        Optional<Task> existingTask = taskRepository.findById(id);
        if (existingTask.isPresent()) {
            Task taskToUpdate = existingTask.get();
            if (task.isCompleted() != null) {
                taskToUpdate.setCompleted(task.isCompleted());
            }
            if (task.getTitle() != null) {
                taskToUpdate.setTitle(task.getTitle());
            }
            return taskRepository.save(taskToUpdate);
        }
        throw new RuntimeException("task not found");
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}

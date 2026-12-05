package com.taskapi.demo.controller;

import com.taskapi.demo.model.Task;
import com.taskapi.demo.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {
    public final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/api/task")
    public List<Task> getTasks() {
        return taskService.getAllTasks();
    }

    @PostMapping("/api/task")
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @PutMapping("/api/task/{id}")
    public Task changeTask(@RequestBody Task task, @PathVariable Long id) {
        return taskService.changeTask(task, id);
    }

    @PatchMapping("/api/task/{id}")
    public Task changePartialTask(@RequestBody Task task, @PathVariable Long id) {
        return taskService.changePartialTask(task, id);
    }

    @DeleteMapping("/api/task/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);

        return "redirect:/";
    }
}
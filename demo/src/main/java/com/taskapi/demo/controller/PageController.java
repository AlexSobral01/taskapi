package com.taskapi.demo.controller;

import com.taskapi.demo.model.Task;
import com.taskapi.demo.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {

    private final TaskService taskService;

    public PageController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String mainPage(Model model) {

        model.addAttribute("tasks", taskService.getAllTasks());

        return "index";
    }

    @PostMapping("/task")
    public String addTask(@RequestParam String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);

        taskService.createTask(task);

        return "redirect:/";
    }

    @ResponseBody
    @PatchMapping("/task/{id}")
    public ResponseEntity<Void> changePartialTask(@RequestBody Task task, @PathVariable Long id) {
        taskService.changePartialTask(task, id);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/task/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);

        return ResponseEntity.ok().build();
    }
}

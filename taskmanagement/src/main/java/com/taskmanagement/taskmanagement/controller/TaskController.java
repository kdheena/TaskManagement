package com.taskmanagement.taskmanagement.controller;

import com.taskmanagement.taskmanagement.model.Task;
import com.taskmanagement.taskmanagement.service.TaskService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("task", new Task());
        model.addAttribute("tasks", taskService.getAllTasks());

        return "Task";
    }

    @PostMapping("/tasks/save")
    public String saveTask(@ModelAttribute("task") Task task) {

        taskService.saveTask(task);

        return "redirect:/";
    }

}
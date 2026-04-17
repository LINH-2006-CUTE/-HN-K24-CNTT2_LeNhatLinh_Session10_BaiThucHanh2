package com.example.hnk24_lenhatlinh_session10.controller;

import com.example.hnk24_lenhatlinh_session10.model.entity.TaskItem;
import jakarta.validation.Valid;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private List<TaskItem> tasks = new ArrayList<>();
    public TaskController() {
        tasks.add(new TaskItem("1", " Python", LocalDate.now().plusDays(3), "HIGH"));
        tasks.add(new TaskItem("2", "Java", LocalDate.now().plusDays(5), "MEDIUM"));
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/save")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem task,
                           BindingResult result) {
        if (result.hasErrors()) {
            return "task-form";
        }
        tasks.add(task);
        return "redirect:/tasks";
    }
}


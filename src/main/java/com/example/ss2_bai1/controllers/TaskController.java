package com.example.ss2_bai1.controllers;

import com.example.ss2_bai1.models.Task;
import com.example.ss2_bai1.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TaskController {
    @Autowired
    public TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("tasks")
//    @ResponseBody
    public List<Task> getTasks(){
        return  taskService.findAllTasks();
    }
}

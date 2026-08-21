package com.example.ss2_bai1.controllers;

import com.example.ss2_bai1.models.Task;
import com.example.ss2_bai1.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class TaskController {
    @Autowired
    public TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
//    @ResponseBody
    public ResponseEntity<List<Task>> getTasks(@RequestParam(name = "search" ,required = false) String keyword){
        List<Task> taskList = taskService.findAllTasks();
        if(keyword != null){
            taskList = taskList.stream().filter((Task t)-> t.getTitle().contains(keyword)).collect(Collectors.toList());
        }
        return  ResponseEntity.ok(taskList);
    }
}

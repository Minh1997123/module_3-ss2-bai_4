package com.example.ss2_bai1.controllers;

import com.example.ss2_bai1.models.Task;
import com.example.ss2_bai1.models.User;
import com.example.ss2_bai1.services.TaskService;
import com.example.ss2_bai1.services.UserService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class TaskController {
    @Autowired
    public TaskService taskService;
    public UserService userService;


    public TaskController(TaskService taskService , UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @GetMapping("tasks")
//    @ResponseBody
    public ResponseEntity<List<Task>> getTasks(@RequestParam(name = "search" ,required = false) String keyword){
        List<Task> taskList = taskService.findAllTasks();
        if(keyword != null){
            taskList = taskList.stream().filter((Task t)-> t.getTitle().contains(keyword)).collect(Collectors.toList());
        }
        return  ResponseEntity.ok(taskList);
    }

    @PostMapping("tasks")
    public  ResponseEntity<String> getUserById(@RequestBody Task newTask){
        Integer idAssignedTo = newTask.getAssignedTo();
        HttpStatus status = HttpStatus.CREATED;
        if(!userService.findById(idAssignedTo)){
            status = HttpStatus.BAD_REQUEST;
            return  ResponseEntity.status(status).body("Không tìm thấy người nhận task");
        }
        taskService.createdTask(newTask);
        return  ResponseEntity.status(status).body("Tạo thành công");
    }
}

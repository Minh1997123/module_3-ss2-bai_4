package com.example.ss2_bai1.services;

import com.example.ss2_bai1.models.Task;
import com.example.ss2_bai1.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    public TaskRepository taskRepository ;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }


    public List<Task> findAllTasks (){
        return  taskRepository.findAll();
    }
    public void  createdTask ( Task newTask ){ taskRepository.createdTask(newTask);}
}

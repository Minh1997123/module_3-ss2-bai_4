package com.example.ss2_bai1.controllers;


import com.example.ss2_bai1.models.User;
import com.example.ss2_bai1.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    public UserService userService;


    public UserController(UserService userService ) {
        this.userService = userService;
    }

    @GetMapping("users")
//    @ResponseBody
    public List<User> getUsers(){
        return  userService.findAllUser();
    }


}

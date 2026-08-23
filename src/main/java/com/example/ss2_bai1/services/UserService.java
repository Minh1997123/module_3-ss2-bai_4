package com.example.ss2_bai1.services;


import com.example.ss2_bai1.models.User;
import com.example.ss2_bai1.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    public UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAllUser (){
        return  userRepository.findAll();
    }
    public  boolean findById(Integer id){ return  userRepository.findById(id);}
}

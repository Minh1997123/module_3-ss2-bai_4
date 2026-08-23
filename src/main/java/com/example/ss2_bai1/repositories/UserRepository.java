package com.example.ss2_bai1.repositories;

import com.example.ss2_bai1.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

@Repository
public class UserRepository {
    List<User> users = new ArrayList<>();

    public UserRepository(){
        users.add(new User(1, "nguyena", "nguyena@gmail.com", "ADMIN"));
        users.add(new User(2, "tranb", "tranb@gmail.com", "USER"));
        users.add(new User(3, "lethic", "lethic@gmail.com", "USER"));
    }

    public List<User> findAll(){
        return  users;
    }


    public Boolean findById( int id ){
        return this.users.stream().anyMatch(((User u) -> u.getId() == id));
    }
}

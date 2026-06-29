package com.example.library.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library.entity.User;
import com.example.library.repository.UserRepository;



@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User login(String username, String password) {

        return repository.findByUsernameAndPassword(username, password);

    }

}

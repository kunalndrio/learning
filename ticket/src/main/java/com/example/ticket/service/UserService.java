package com.example.ticket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ticket.entity.User;
import com.example.ticket.repository.UserRepository;

@Service
public class UserService {
@Autowired
UserRepository repository;

public User login(String username,String password) {
	return repository.findByUsernameAndPassword(username, password);
}
}

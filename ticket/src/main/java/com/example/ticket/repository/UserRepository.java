package com.example.ticket.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ticket.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	User findByUsernameAndPassword(String username, String password);
	
}

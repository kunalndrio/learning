package com.example.ticket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.ticket.entity.User;

import jakarta.servlet.http.HttpSession;

@Controller
public class DashboardController {

	@GetMapping("/dashboard")
	public String dasboard(HttpSession httpSession) {
		User user = (User) httpSession.getAttribute("loggedUser");
		if(user==null) {
			return "redirect:/";
		}
		
		return "dashboard";
	}
}

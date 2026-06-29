package com.example.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.library.entity.User;
import com.example.library.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
@Autowired
private UserService service;

@GetMapping("/")
public String loginPage() {
	return "login";
}
@PostMapping("/login")
public String login(@RequestParam String username,@RequestParam String password,
		HttpSession httpSession , Model model) {
	User user = service.login(username, password);
	if(user !=null) {
		httpSession.setAttribute("loggedUser", user);
		 return "redirect:/dashboard";
	}
	 model.addAttribute("message", "Invalid Username or Password");

     return "login";
}
@GetMapping("/logout")
public String logout(HttpSession session) {

    session.invalidate();

    return "redirect:/";
}
}

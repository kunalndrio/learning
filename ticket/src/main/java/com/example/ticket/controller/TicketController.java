package com.example.ticket.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.ticket.entity.Ticket;
import com.example.ticket.service.TicketService;

@Controller
public class TicketController {
	@Autowired
	TicketService service;
	@GetMapping("/ticket/create")
	
	public String createTicketPage() {
		return "create-ticket";
	}
	
	@PostMapping("/ticket/save")
	public String saveTicket(@ModelAttribute Ticket ticket) {
		service.saveTicket(ticket);
		return "redirect:/ticket/all";
	}
	
	@GetMapping("/ticket/all")
	public String getAllTickets(Model model) {
		List<Ticket> tickets = service.getAllTickets();
		model.addAttribute("tickets",tickets);
		return "tickets";
	}
	
	@GetMapping("/ticket/edit/{id}")
	public String editTicket(@PathVariable Integer id, Model model) {

	    Ticket ticket = service.getTicketById(id);

	    model.addAttribute("ticket", ticket);

	    return "edit-ticket";
	}
	@PostMapping("/ticket/update")
	public String updateTicket(@ModelAttribute Ticket ticket) {

	    service.updateTicket(ticket);

	    return "redirect:/ticket/all";

	}
	
	@GetMapping("/ticket/delete/{id}")
	public String deleteTicket(@PathVariable Integer id) {

	    service.deleteTicket(id);

	    return "redirect:/ticket/all";
	}

}

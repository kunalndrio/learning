package com.example.ticket.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ticket.entity.Ticket;
import com.example.ticket.repository.TicketRepository;

@Service
public class TicketService {
	@Autowired
 TicketRepository repository;
	
	public void saveTicket(Ticket ticket) {
		repository.save(ticket);
	}
	
	public List<Ticket> getAllTickets(){
		return repository.findAll();
	}
	public Ticket getTicketById(Integer id) {

	    return repository.findById(id).orElse(null);

	}
	public void updateTicket(Ticket ticket) {

	    repository.save(ticket);

	}
	
	public void deleteTicket(Integer id) {

	    repository.deleteById(id);

	}
}

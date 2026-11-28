package in.vj.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.vj.model.Passenger;
import in.vj.model.Ticket;
import in.vj.service.TicketService;

@Controller
public class TicketController 
{
	@Autowired
	private TicketService service;
	
	@PostMapping("/book-ticket")
	public String bookTicket(@ModelAttribute Passenger passenger, Model model )
	{
		Integer ticketNumber = service.registerPassenger(passenger);
		model.addAttribute("ticketNumber", ticketNumber);
		return "index"; // Logical view name
	}
	
	
	@GetMapping("/passenger-form")
	public String bookTicketFrom(@ModelAttribute Passenger passenger, Model model )
	{
		model.addAttribute("passenger", new Passenger());
		return "index"; // Logical view name
	}
	
	
	@GetMapping("/ticket-form")
	public String ticketFrom(@ModelAttribute Passenger passenger, Model model )
	{
		model.addAttribute("passenger", new Passenger());
		return "ticket-form"; // Logical view name
	}

	
	@GetMapping("/get-ticket")
	public String getTicketFrom(@RequestParam("ticketNumber") Integer ticketNumber, Model model )
	{
		Ticket ticket = service.getFullTicket(ticketNumber);
		model.addAttribute("ticket", ticket);
		return "ticket-info"; // Logical view name
	}
}

package in.vj.service;

import in.vj.model.Passenger;
import in.vj.model.Ticket;

public interface TicketService 
{
	 public Integer registerPassenger(Passenger passanger);
	 public Ticket getFullTicket(Integer ticketNumber);
	 
}

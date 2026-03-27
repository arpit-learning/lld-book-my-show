package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.exceptions.InvalidShowSeatException;
import dev.arpit.bookMyShow.models.Show;
import dev.arpit.bookMyShow.models.ShowSeat;
import dev.arpit.bookMyShow.models.Ticket;
import dev.arpit.bookMyShow.models.User;

import java.util.List;

public interface ITicketService {
  Ticket bookTicket(Show show, List<ShowSeat> showSeats, User user) throws InvalidShowSeatException;
}

package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.InvalidShowSeatException;
import dev.arpit.bookMyShow.models.*;
import dev.arpit.bookMyShow.models.constants.ShowSeatStatus;
import dev.arpit.bookMyShow.models.constants.TicketStatus;
import dev.arpit.bookMyShow.repositories.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService implements ITicketService {
    @Autowired
    private TicketRepository ticketRepository;
    @Autowired
    private IShowSeatService iShowSeatService;
    @Autowired
    private IUserService iUserService;

    @Override
    public Ticket bookTicket(Show show, List<ShowSeat> showSeats, User user) throws InvalidShowSeatException {
        for(ShowSeat showSeat : showSeats) {
            if (showSeat == null) {
                throw new InvalidShowSeatException(
                    ResponseCode.ECOM_FAILURE_400,
                    "Invalid show seat",
                    "Invalid show seat"
                );
            }
            if (showSeat.getStatus() != ShowSeatStatus.AVAILABLE) {
                throw new InvalidShowSeatException(
                    ResponseCode.ECOM_FAILURE_400,
                    "Show seat with id " + showSeat.getId() + " is not available",
                    "Show seat with id " + showSeat.getId() + " is not available"
                );
            }
        }

        for(ShowSeat showSeat: showSeats) {
            showSeat.setStatus(ShowSeatStatus.PARKED);
            iShowSeatService.save(showSeat);
        }

        List<Seat> seats = showSeats.stream().map(ShowSeat::getSeat).toList();

        Ticket ticket = new Ticket(
            null,
            show,
            seats,
            LocalDateTime.now(),
            user,
            TicketStatus.PARKED,
            null
        );
        return ticketRepository.save(ticket);
    }
}

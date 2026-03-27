package dev.arpit.bookMyShow.mappers;

import dev.arpit.bookMyShow.dtos.*;
import dev.arpit.bookMyShow.models.*;

public class TicketDTOs {
  public static BookTicketResponseDTO getBookTicketResponseDto(Ticket ticket) {
    return new BookTicketResponseDTO(
        TicketDTOs.getTicketResponseDto(ticket)
    );
  }

  public static TicketResponseDto getTicketResponseDto (Ticket ticket) {
    return new TicketResponseDto(
        ticket.getId(),
        ticket.getUniqueCode(),
        ShowDTOs.getShowResponseDto(ticket.getShow()),
        SeatDTOs.getSeatsResponseDto(ticket.getSeats()),
        ticket.getTimeOfBooking(),
        UserDTOs.getUserResponseDto(ticket.getUser()),
        ticket.getStatus().toString(),
        PaymentDTOs.getPaymentResponseDto(ticket.getPayment())
    );
  }
}

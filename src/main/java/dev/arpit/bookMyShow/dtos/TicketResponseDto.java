package dev.arpit.bookMyShow.dtos;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class TicketResponseDto {
  private long id;
  private String uniqueCode;
  private ShowResponseDto show;
  private List<SeatResponseDto> seats;
  private LocalDateTime timeOfBooking;
  private UserResponseDto user;
  private String status;
  private PaymentResponseDto payment;
}

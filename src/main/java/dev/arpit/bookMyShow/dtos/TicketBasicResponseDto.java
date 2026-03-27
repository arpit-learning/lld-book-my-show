package dev.arpit.bookMyShow.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TicketBasicResponseDto {
  private long id;
  private String uniqueCode;
  private LocalDateTime timeOfBooking;
  private String status;
}

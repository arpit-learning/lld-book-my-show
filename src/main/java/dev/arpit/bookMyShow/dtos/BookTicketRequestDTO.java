package dev.arpit.bookMyShow.dtos;

import lombok.Data;

import java.util.List;

@Data
public class BookTicketRequestDTO {
  private Long showId;
  private List<Long> showSeatIds;
  private Long userId;
}

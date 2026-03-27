package dev.arpit.bookMyShow.dtos;

import lombok.*;

@Data
@AllArgsConstructor
public class SeatResponseDto {
  private long id;
  private String name;
  private String seatType;
  private String status;
}

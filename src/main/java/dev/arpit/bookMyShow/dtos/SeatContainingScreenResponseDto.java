package dev.arpit.bookMyShow.dtos;

import lombok.Data;

@Data
public class SeatContainingScreenResponseDto {
  private long id;
  private String name;
  private String seatType;
  private ScreenResponseDto screen;
  private String status;
}

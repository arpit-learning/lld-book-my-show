package dev.arpit.bookMyShow.dtos;

import lombok.Data;

import java.util.List;

@Data
public class ScreenContainingSeatsResponseDto {
  private long id;
  private String name;
  private List<SeatResponseDto> seats;
  private String status;
  private List<String> features;
}

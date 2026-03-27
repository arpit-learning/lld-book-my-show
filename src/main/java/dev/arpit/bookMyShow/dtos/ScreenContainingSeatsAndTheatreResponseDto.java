package dev.arpit.bookMyShow.dtos;

import lombok.Data;

import java.util.List;

@Data
public class ScreenContainingSeatsAndTheatreResponseDto {
  private long id;
  private String name;
  private List<SeatResponseDto> seats;
  private String status;
  private List<String> features;
  private TheatreResponseDto theatre;
}

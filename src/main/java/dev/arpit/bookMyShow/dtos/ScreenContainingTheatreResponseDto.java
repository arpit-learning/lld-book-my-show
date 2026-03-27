package dev.arpit.bookMyShow.dtos;

import lombok.Data;

import java.util.List;

@Data
public class ScreenContainingTheatreResponseDto {
  private long id;
  private String name;
  private String status;
  private List<String> features;
  private TheatreResponseDto theatre;
}

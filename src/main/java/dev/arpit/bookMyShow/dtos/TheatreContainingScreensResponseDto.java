package dev.arpit.bookMyShow.dtos;

import dev.arpit.bookMyShow.models.City;
import lombok.Data;

import java.util.List;

@Data
public class TheatreContainingScreensResponseDto {
  private long id;
  private String name;
  private String landmark;
  private List<ScreenResponseDto> screens;
  private City city;
  private String status;
}

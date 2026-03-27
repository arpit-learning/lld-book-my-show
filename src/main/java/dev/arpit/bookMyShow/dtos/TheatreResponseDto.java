package dev.arpit.bookMyShow.dtos;

import dev.arpit.bookMyShow.models.City;
import lombok.*;

@Data
public class TheatreResponseDto {
  private long id;
  private String name;
  private String landmark;
  private City city;
  private String status;
}

package dev.arpit.bookMyShow.dtos;

import lombok.*;

import java.util.List;

@Data
public class CityResponseDto {
  private String name;
  private List<TheatreResponseDto> theatres;
  private String status;
}

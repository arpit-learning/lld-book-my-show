package dev.arpit.bookMyShow.dtos;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
public class MovieResponseDto {
  private long id;
  private String name;
  private String description;
  private String status;
  private List<String> features;
}

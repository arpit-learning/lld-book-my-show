package dev.arpit.bookMyShow.dtos;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ShowContainingMovieResponseDto {
  private long id;
  private LocalDateTime startTime;
  private LocalDateTime endTime;
  private MovieResponseDto movie;
  private List<String> features;
  private String status;
}

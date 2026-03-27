package dev.arpit.bookMyShow.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class ShowContainingScreenAndMovieResponseDto {
  private long id;
  private LocalDateTime startTime;
  private LocalDateTime endTime;
  private ScreenResponseDto screen;
  private MovieResponseDto movie;
  private List<String> features;
  private String status;
}

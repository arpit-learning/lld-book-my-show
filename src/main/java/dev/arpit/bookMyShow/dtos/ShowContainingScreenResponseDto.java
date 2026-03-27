package dev.arpit.bookMyShow.dtos;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ShowContainingScreenResponseDto {
  private long id;
  private LocalDateTime startTime;
  private LocalDateTime endTime;
  private ScreenResponseDto screen;
  private List<String> features;
  private String status;
}

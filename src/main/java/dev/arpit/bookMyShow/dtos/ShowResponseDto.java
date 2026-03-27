package dev.arpit.bookMyShow.dtos;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class ShowResponseDto {
  private long id;
  private LocalDateTime startTime;
  private LocalDateTime endTime;
  private List<String> features;
  private String status;
}

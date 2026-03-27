package dev.arpit.bookMyShow.dtos;

import dev.arpit.bookMyShow.models.SeatTypePricePair;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
public class CreateShowRequestDTO {
  private Long movieId;
  private Long userId;
  private Long screenId;
  private LocalDateTime startTime;
  private LocalDateTime endTime;
  private List<String> features;
  private List<SeatTypePricePair> pricingConfig;
}

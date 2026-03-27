package dev.arpit.bookMyShow.dtos;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
public class ScreenResponseDto {
  private long id;
  private String name;
  private String status;
  private List<String> features;
}

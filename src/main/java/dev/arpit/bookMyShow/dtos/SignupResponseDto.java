package dev.arpit.bookMyShow.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SignupResponseDto {
  private long userId;
  private String name;
  private String email;
}

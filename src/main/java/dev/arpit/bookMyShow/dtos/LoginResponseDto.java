package dev.arpit.bookMyShow.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDto {
  private boolean isLoggedIn;
}

package dev.arpit.bookMyShow.dtos;

import lombok.*;

@Data
@AllArgsConstructor
public class UserResponseDto {
  private long id;
  private String name;
  private String email;
  private String mobile;
}

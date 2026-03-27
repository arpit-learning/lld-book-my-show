package dev.arpit.bookMyShow.mappers;

import dev.arpit.bookMyShow.dtos.*;
import dev.arpit.bookMyShow.models.*;

public class UserDTOs {
  public static UserResponseDto getUserResponseDto(User user) {
    return new UserResponseDto(
        user.getId(),
        user.getName(),
        user.getEmail(),
        user.getMobile()
    );
  }
}

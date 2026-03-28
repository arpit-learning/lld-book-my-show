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

  public static SignupResponseDto getSignupResponseDTO (User user) {
    return new SignupResponseDto(
        user.getId(),
        user.getName(),
        user.getEmail()
    );
  }

  public static LoginResponseDto getLoginResponseDto(boolean isLoggedIn) {
    return new LoginResponseDto(isLoggedIn);
  }
}

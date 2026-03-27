package dev.arpit.bookMyShow.mappers;

import dev.arpit.bookMyShow.dtos.ScreenResponseDto;
import dev.arpit.bookMyShow.models.Screen;

public class ScreenDTOs {
  public static ScreenResponseDto getScreenResponseDto(Screen screen) {
    return new ScreenResponseDto(
        screen.getId(),
        screen.getName(),
        screen.getStatus().toString(),
        screen.getFeatures().stream().map(Enum::toString).toList()
    );
  }
}

package dev.arpit.bookMyShow.mappers;

import dev.arpit.bookMyShow.dtos.ShowResponseDto;
import dev.arpit.bookMyShow.models.Show;

public class ShowDTOs {
  public static ShowResponseDto getShowResponseDto(Show show) {
    return new ShowResponseDto(
        show.getId(),
        show.getStartTime(),
        show.getEndTime(),
        show.getFeatures().stream().map(Enum::toString).toList(),
        show.getStatus().toString()
    );
  }
}

package dev.arpit.bookMyShow.mappers;

import dev.arpit.bookMyShow.dtos.CreateShowResponseDTO;
import dev.arpit.bookMyShow.dtos.ShowContainingScreenAndMovieResponseDto;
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

  public static ShowContainingScreenAndMovieResponseDto getShowContainingScreenAndMovieResponseDto(Show show) {
    return new ShowContainingScreenAndMovieResponseDto(
        show.getId(),
        show.getStartTime(),
        show.getEndTime(),
        ScreenDTOs.getScreenResponseDto(show.getScreen()),
        MovieDTOs.getMovieResponseDto(show.getMovie()),
        show.getFeatures().stream().map(Enum::toString).toList(),
        show.getStatus().toString()
    );
  }

  public static CreateShowResponseDTO getCreateShowResponseDTO(Show show) {
    return new CreateShowResponseDTO(
        ShowDTOs.getShowContainingScreenAndMovieResponseDto(show)
    );
  }
}

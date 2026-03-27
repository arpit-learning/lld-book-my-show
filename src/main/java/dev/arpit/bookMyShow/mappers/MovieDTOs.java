package dev.arpit.bookMyShow.mappers;

import dev.arpit.bookMyShow.dtos.MovieResponseDto;
import dev.arpit.bookMyShow.models.Movie;

public class MovieDTOs {
  public static MovieResponseDto getMovieResponseDto(Movie movie) {
    return new MovieResponseDto(
        movie.getId(),
        movie.getName(),
        movie.getDescription(),
        movie.getStatus().toString(),
        movie.getFeatures().stream().map(Enum::toString).toList()
    );
  }
}

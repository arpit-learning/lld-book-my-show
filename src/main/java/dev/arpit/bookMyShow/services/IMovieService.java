package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.exceptions.InvalidMovieIdException;
import dev.arpit.bookMyShow.models.Movie;

public interface IMovieService {
  Movie findById(long movieId) throws InvalidMovieIdException;
}

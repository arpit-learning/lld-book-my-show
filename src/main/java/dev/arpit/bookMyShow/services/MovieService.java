package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.InvalidMovieIdException;
import dev.arpit.bookMyShow.models.Movie;
import dev.arpit.bookMyShow.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieService implements IMovieService {
    @Autowired
    private MovieRepository movieRepository;

    public Movie findById(long movieId) throws InvalidMovieIdException {
        return movieRepository
            .findById(movieId)
            .orElseThrow(() ->
                new InvalidMovieIdException(
                    ResponseCode.ECOM_FAILURE_400,
                    "User not found",
                    "User not found"
                )
            );
    }
}

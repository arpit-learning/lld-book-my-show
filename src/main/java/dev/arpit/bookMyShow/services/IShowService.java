package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.exceptions.InvalidShowIdException;
import dev.arpit.bookMyShow.models.Show;

public interface IShowService {
    Show findById(long showId) throws InvalidShowIdException;
}

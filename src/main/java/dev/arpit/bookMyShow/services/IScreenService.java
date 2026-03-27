package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.exceptions.InvalidScreenIdException;
import dev.arpit.bookMyShow.models.Screen;

public interface IScreenService {
  Screen findById(long screenId) throws InvalidScreenIdException;
}

package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.exceptions.*;
import dev.arpit.bookMyShow.models.*;

import java.time.LocalDateTime;
import java.util.List;

public interface IShowService {
  Show findById(long showId) throws InvalidShowIdException;
  Show createShow(User user, Movie movie, Screen screen, LocalDateTime startTime, LocalDateTime endTime, List<SeatTypePricePair> pricingConfig, List<String> features) throws FeatureNotSupportedByScreenException, FeatureNotSupportedByMovieException, InvalidShowTimingException, UnAuthorizedAccessException;
}

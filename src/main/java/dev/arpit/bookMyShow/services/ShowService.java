package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.*;
import dev.arpit.bookMyShow.models.*;
import dev.arpit.bookMyShow.models.constants.Feature;
import dev.arpit.bookMyShow.models.constants.SeatType;
import dev.arpit.bookMyShow.models.constants.ShowStatus;
import dev.arpit.bookMyShow.models.constants.UserType;
import dev.arpit.bookMyShow.repositories.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShowService implements IShowService {
  @Autowired
  private ShowRepository showRepository;
  @Autowired
  private IShowSeatService iShowSeatService;
  @Autowired
  private IShowSeatTypePricingService iShowSeatTypePricingService;

  @Override
  public Show findById(long showId) throws InvalidShowIdException {
    return showRepository
        .findById(showId)
        .orElseThrow(() ->
            new InvalidShowIdException(
                ResponseCode.ECOM_FAILURE_400,
                "User not found",
                "User not found"
            )
        );
  }

  @Override
  public Show createShow (User user, Movie movie, Screen screen, LocalDateTime startTime, LocalDateTime endTime, List<SeatTypePricePair> pricingConfig, List<String> featuresStr) throws FeatureNotSupportedByScreenException, FeatureNotSupportedByMovieException, InvalidShowTimingException, UnAuthorizedAccessException {

    if(user.getType() != UserType.ADMIN) {
      throw new UnAuthorizedAccessException(
          ResponseCode.ECOM_FAILURE_400,
          "User is not authorized to create a show",
          "User is not authorized to create a show"
      );
    }

    if(startTime.isBefore(LocalDateTime.now())) {
      throw new InvalidShowTimingException(
          ResponseCode.ECOM_FAILURE_400,
          "Start time should be after current time",
          "Start time should be after current time"
      );
    }

    if(endTime.isBefore(startTime)) {
      throw new InvalidShowTimingException(
          ResponseCode.ECOM_FAILURE_400,
          "End time should be after start time",
          "End time should be after start time"
      );
    }

    List<Feature> features = featuresStr.stream().map(Feature::valueOf).toList();

    for(Feature feature: features) {
      if(!screen.getFeatures().contains(feature)) {
        throw new FeatureNotSupportedByScreenException(
            ResponseCode.ECOM_FAILURE_400,
            "Feature " + feature + " is not supported by screen " + screen.getName(),
            "Feature " + feature + " is not supported by screen " + screen.getName()
        );
      }
      if(!movie.getFeatures().contains(feature)) {
        throw new FeatureNotSupportedByMovieException(
            ResponseCode.ECOM_FAILURE_400,
            "Feature " + feature + " is not supported by screen " + movie.getName(),
            "Feature " + feature + " is not supported by screen " + movie.getName()
            );
      }
    }

    Show show = new Show(
        startTime,
        endTime,
        screen,
        movie,
        features,
        ShowStatus.YET_TO_START
    );

    show = showRepository.save(show);
    createShowSeats(show);
    createSeatTypeShow(show, pricingConfig);
    return show;
  }

  private void createShowSeats(Show show) {
    Screen screen = show.getScreen();
    List<Seat> seats = screen.getSeats();
    for(Seat seat : seats) {
      iShowSeatService.createShowSeat(show, seat);
    }
  }

  private void createSeatTypeShow(Show show, List<SeatTypePricePair> pricingConfig) {
    for(SeatTypePricePair pair : pricingConfig) {
      SeatType seatType = pair.getSeatType();
      double price = pair.getPrice();
      iShowSeatTypePricingService.createShowSeatPricing(show, seatType, price);
    }
  }
}

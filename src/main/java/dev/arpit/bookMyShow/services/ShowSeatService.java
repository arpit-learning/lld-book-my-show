package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.InvalidShowSeatIdException;
import dev.arpit.bookMyShow.models.Seat;
import dev.arpit.bookMyShow.models.Show;
import dev.arpit.bookMyShow.models.ShowSeat;
import dev.arpit.bookMyShow.models.constants.ShowSeatStatus;
import dev.arpit.bookMyShow.repositories.ShowSeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShowSeatService implements IShowSeatService {
  @Autowired
  private ShowSeatRepository showSeatRepository;

  @Override
  public ShowSeat findById(long showSeatId) throws InvalidShowSeatIdException {
      return showSeatRepository
          .findById(showSeatId)
          .orElseThrow(() ->
              new InvalidShowSeatIdException(
                  ResponseCode.ECOM_FAILURE_400,
                  "Show seat with id " + showSeatId + " not found",
                  "Show seat with id " + showSeatId + " not found"
              )
          );
  }

  @Override
  public ShowSeat save(ShowSeat showSeat) {
      return showSeatRepository
          .save(showSeat);
  }

  @Override
  public ShowSeat createShowSeat(Show show, Seat seat) {
    ShowSeat showSeat = new ShowSeat(
        show,
        seat,
        ShowSeatStatus.AVAILABLE
    );
    return showSeatRepository.save(showSeat);
  }
}

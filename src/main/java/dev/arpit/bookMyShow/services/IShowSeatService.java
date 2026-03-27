package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.exceptions.InvalidShowSeatIdException;
import dev.arpit.bookMyShow.models.Seat;
import dev.arpit.bookMyShow.models.Show;
import dev.arpit.bookMyShow.models.ShowSeat;

public interface IShowSeatService {
  ShowSeat findById(long showSeatId) throws InvalidShowSeatIdException;
  ShowSeat save(ShowSeat showSeat);
  ShowSeat createShowSeat(Show show, Seat seat);
}

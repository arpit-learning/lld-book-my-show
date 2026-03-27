package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.models.Show;
import dev.arpit.bookMyShow.models.ShowSeatTypePricing;
import dev.arpit.bookMyShow.models.constants.SeatType;

public interface IShowSeatTypePricingService {
  ShowSeatTypePricing createShowSeatPricing(Show show, SeatType seatType, double price);
}

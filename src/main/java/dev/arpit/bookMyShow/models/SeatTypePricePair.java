package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.SeatType;
import lombok.Data;

@Data
public class SeatTypePricePair {
  private SeatType seatType;
  private double price;
}

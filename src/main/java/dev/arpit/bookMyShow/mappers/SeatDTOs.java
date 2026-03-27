package dev.arpit.bookMyShow.mappers;

import dev.arpit.bookMyShow.dtos.SeatResponseDto;
import dev.arpit.bookMyShow.models.Seat;

import java.util.List;

public class SeatDTOs {
  public static SeatResponseDto getSeatResponseDto(Seat seat) {
    return new SeatResponseDto(
        seat.getId(),
        seat.getName(),
        seat.getSeatType().toString(),
        seat.getStatus().toString()
    );
  }

  public static List<SeatResponseDto> getSeatsResponseDto(List<Seat> seats) {
    return seats.stream().map(SeatDTOs::getSeatResponseDto).toList();
  }
}

package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.InvalidShowSeatIdException;
import dev.arpit.bookMyShow.models.ShowSeat;
import dev.arpit.bookMyShow.repositories.ShowSeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShowSeatService implements IShowSeatService {
    @Autowired
    private ShowSeatRepository showSeatRepository;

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

    public ShowSeat save(ShowSeat showSeat) {
        return showSeatRepository
            .save(showSeat);
    }
}

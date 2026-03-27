package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.InvalidShowIdException;
import dev.arpit.bookMyShow.models.Show;
import dev.arpit.bookMyShow.repositories.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShowService implements IShowService {
    @Autowired
    private ShowRepository showRepository;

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
}

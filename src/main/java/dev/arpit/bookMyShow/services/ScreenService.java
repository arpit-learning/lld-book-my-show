package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.InvalidScreenIdException;
import dev.arpit.bookMyShow.models.Screen;
import dev.arpit.bookMyShow.repositories.ScreenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ScreenService implements IScreenService {
    @Autowired
    private ScreenRepository screenRepository;

    public Screen findById(long movieId) throws InvalidScreenIdException {
        return screenRepository
            .findById(movieId)
            .orElseThrow(() ->
                new InvalidScreenIdException(
                    ResponseCode.ECOM_FAILURE_400,
                    "User not found",
                    "User not found"
                )
            );
    }
}

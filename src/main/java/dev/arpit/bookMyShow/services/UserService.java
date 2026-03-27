package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.InvalidUserIdException;
import dev.arpit.bookMyShow.models.User;
import dev.arpit.bookMyShow.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService implements IUserService {
    @Autowired
    private UserRepository userRepository;

    public User findById(long userId) throws InvalidUserIdException {
        return userRepository
            .findById(userId)
            .orElseThrow(() ->
                new InvalidUserIdException(
                    ResponseCode.ECOM_FAILURE_400,
                    "User not found",
                    "User not found"
                )
            );
    }
}

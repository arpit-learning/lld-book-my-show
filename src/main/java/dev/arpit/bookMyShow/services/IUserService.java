package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.exceptions.InvalidUserIdException;
import dev.arpit.bookMyShow.models.User;

public interface IUserService {
    User findById(long userId) throws InvalidUserIdException;
}

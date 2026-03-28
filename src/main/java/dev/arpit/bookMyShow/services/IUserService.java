package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.exceptions.InvalidLoginException;
import dev.arpit.bookMyShow.exceptions.InvalidSignupException;
import dev.arpit.bookMyShow.exceptions.InvalidUserIdException;
import dev.arpit.bookMyShow.models.User;

public interface IUserService {
  User findById(long userId) throws InvalidUserIdException;
  User signup(String name, String email, String password) throws InvalidSignupException;
  boolean login(String email, String password) throws InvalidLoginException;
}

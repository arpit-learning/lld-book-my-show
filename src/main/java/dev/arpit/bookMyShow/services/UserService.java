package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.configs.BCryptEncoder;
import dev.arpit.bookMyShow.dtos.ResponseCode;
import dev.arpit.bookMyShow.exceptions.InvalidLoginException;
import dev.arpit.bookMyShow.exceptions.InvalidSignupException;
import dev.arpit.bookMyShow.exceptions.InvalidUserIdException;
import dev.arpit.bookMyShow.models.User;
import dev.arpit.bookMyShow.models.constants.UserType;
import dev.arpit.bookMyShow.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements IUserService {
  @Autowired
  private UserRepository userRepository;
  @Autowired
  private BCryptEncoder bCryptEncoder;

  @Override
  public User findById (long userId) throws InvalidUserIdException {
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

  @Override
  public User signup (String name, String email, String password) throws InvalidSignupException {
    if(userRepository.findByEmail(email).isPresent()) {
      throw new InvalidSignupException(
          ResponseCode.ECOM_FAILURE_400,
          "user with email " + email + " already exists",
          "User already exists"
      );
    }

    User user = new User(
        name,
        email,
        null,
        bCryptEncoder.encode(password),
        UserType.CUSTOMER
    );

    return userRepository.save(user);
  }

  @Override
  public boolean login (String email, String password) throws InvalidLoginException {
    Optional<User> user = userRepository.findByEmail(email);
    if (user.isEmpty()) {
      throw new InvalidLoginException(
          ResponseCode.ECOM_FAILURE_400,
          "user with email " + email + " not found",
          "User not found"
      );
    }

    return bCryptEncoder.matches(password, user.get().getPassword());

  }
}

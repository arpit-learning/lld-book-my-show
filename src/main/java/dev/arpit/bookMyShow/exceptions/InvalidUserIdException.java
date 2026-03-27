package dev.arpit.bookMyShow.exceptions;

import dev.arpit.bookMyShow.dtos.ResponseCode;

public class InvalidUserIdException extends BaseException {
  public InvalidUserIdException (ResponseCode responseCode, String message, String displayMessage) {
    super(responseCode, message, displayMessage);
  }
}

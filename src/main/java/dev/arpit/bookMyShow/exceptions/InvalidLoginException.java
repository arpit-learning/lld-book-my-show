package dev.arpit.bookMyShow.exceptions;

import dev.arpit.bookMyShow.dtos.ResponseCode;

public class InvalidLoginException extends BaseException {
  public InvalidLoginException (ResponseCode responseCode, String message, String displayMessage) {
    super(responseCode, message, displayMessage);
  }
}

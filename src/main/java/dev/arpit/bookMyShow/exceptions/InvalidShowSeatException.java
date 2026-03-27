package dev.arpit.bookMyShow.exceptions;

import dev.arpit.bookMyShow.dtos.ResponseCode;

public class InvalidShowSeatException extends BaseException {
  public InvalidShowSeatException (ResponseCode responseCode, String message, String displayMessage) {
    super(responseCode, message, displayMessage);
  }
}

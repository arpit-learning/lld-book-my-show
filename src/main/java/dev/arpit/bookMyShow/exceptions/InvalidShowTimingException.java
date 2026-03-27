package dev.arpit.bookMyShow.exceptions;

import dev.arpit.bookMyShow.dtos.ResponseCode;

public class InvalidShowTimingException extends BaseException {
  public InvalidShowTimingException (ResponseCode responseCode, String message, String displayMessage) {
    super(responseCode, message, displayMessage);
  }
}

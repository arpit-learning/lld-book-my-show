package dev.arpit.bookMyShow.exceptions;

import dev.arpit.bookMyShow.dtos.ResponseCode;

public class InvalidCreateShowRequestDtoException extends BaseException {
  public InvalidCreateShowRequestDtoException (ResponseCode responseCode, String message, String displayMessage) {
    super(responseCode, message, displayMessage);
  }
}

package dev.arpit.bookMyShow.exceptions;

import dev.arpit.bookMyShow.dtos.ResponseCode;
import lombok.Data;

@Data
public class BaseException extends Exception {
  private ResponseCode code;
  private String displayMessage;

  public BaseException (ResponseCode code, String message, String displayMessage) {
    this.code = code;
    super(message);
    this.displayMessage = displayMessage;
  }
}

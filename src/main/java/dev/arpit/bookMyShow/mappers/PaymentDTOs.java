package dev.arpit.bookMyShow.mappers;

import dev.arpit.bookMyShow.dtos.*;
import dev.arpit.bookMyShow.models.*;

public class PaymentDTOs {
  public static PaymentResponseDto getPaymentResponseDto(Payment payment) {
    return new PaymentResponseDto(
        payment.getId(),
        payment.getUniqueCode(),
        payment.getStatus().toString(),
        payment.getTotalAmount()
    );
  }
}

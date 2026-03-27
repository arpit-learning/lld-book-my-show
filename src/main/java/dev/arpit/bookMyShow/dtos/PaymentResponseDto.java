package dev.arpit.bookMyShow.dtos;

import lombok.*;

@Data
@AllArgsConstructor
public class PaymentResponseDto {
  private long id;
  private String uniqueCode;
  private String status;
  private double totalAmount;
}

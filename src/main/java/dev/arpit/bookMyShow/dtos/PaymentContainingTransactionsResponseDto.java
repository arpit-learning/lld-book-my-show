package dev.arpit.bookMyShow.dtos;

import lombok.Data;

import java.util.List;

@Data
public class PaymentContainingTransactionsResponseDto {
  private long id;
  private String uniqueCode;
  private String status;
  private List<TransactionResponseDto> transactions;
  private double totalAmount;
}

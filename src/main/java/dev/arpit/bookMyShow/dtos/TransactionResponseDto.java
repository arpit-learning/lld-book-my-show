package dev.arpit.bookMyShow.dtos;

import lombok.*;

@Data
public class TransactionResponseDto {
  private long id;
  private String uniqueCode;
  private String type;
  private String status;
  private double amount;
}

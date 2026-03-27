package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.TransactionStatus;
import dev.arpit.bookMyShow.models.constants.TransactionType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_transaction")
public class Transaction extends BaseModel {
  @Column(nullable = false, unique = true)
  private String uniqueCode;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TransactionType type;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TransactionStatus status;
  @Column(nullable = false)
  private double amount;
}

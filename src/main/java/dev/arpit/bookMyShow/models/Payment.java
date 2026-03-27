package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_payment")
public class Payment extends BaseModel {
  @Column(nullable = false, unique = true)
  private String uniqueCode;
  @Enumerated(EnumType.ORDINAL)
  @Column(nullable = false)
  private PaymentStatus status;
  @ToString.Exclude
  @OneToMany
  @JoinColumn(name = "payment_id", referencedColumnName = "id")
  private List<Transaction> transactions;
  @Column(nullable = false)
  private double totalAmount;
}

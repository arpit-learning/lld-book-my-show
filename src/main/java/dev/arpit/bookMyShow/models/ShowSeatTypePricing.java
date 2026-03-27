package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.SeatType;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_show_seat_pricing")
public class ShowSeatTypePricing extends BaseModel {
  @ManyToOne(optional = false)
  @JoinColumn(name = "show_id", referencedColumnName = "id")
  private Show show;
  @Enumerated(EnumType.ORDINAL)
  @Column(nullable = false)
  private SeatType seatType;
  @Column(nullable = false)
  private double price;
}

package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.SeatStatus;
import dev.arpit.bookMyShow.models.constants.SeatType;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_seat")
public class Seat extends BaseModel {
  @Column(nullable = false)
  private String name;
  @Enumerated(EnumType.ORDINAL)
  @Column(nullable = false)
  private SeatType seatType;
  @ManyToOne(optional = false)
  @JoinColumn(name = "screen_id", referencedColumnName = "id")
  private Screen screen;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private SeatStatus status;
}

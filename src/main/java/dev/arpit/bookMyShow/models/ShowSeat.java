package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.ShowSeatStatus;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_show_seat")
public class ShowSeat extends BaseModel {
  @ManyToOne(optional = false)
  @JoinColumn(name = "show_id", referencedColumnName = "id")
  private Show show;
  @ManyToOne(optional = false)
  @JoinColumn(name = "seat_id", referencedColumnName = "id")
  private Seat seat;
  @Enumerated(EnumType.ORDINAL)
  @Column(nullable = false)
  private ShowSeatStatus status;
}

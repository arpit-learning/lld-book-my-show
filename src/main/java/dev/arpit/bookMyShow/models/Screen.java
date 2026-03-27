package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.Feature;
import dev.arpit.bookMyShow.models.constants.ScreenStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_screen")
public class Screen extends BaseModel {
  @Column(nullable = false)
  private String name;
  @ToString.Exclude
  @OneToMany(mappedBy = "screen")
  private List<Seat> seats;
  @Enumerated(EnumType.ORDINAL)
  @Column(nullable = false)
  private ScreenStatus status;
  @Enumerated(EnumType.ORDINAL)
  @ElementCollection
  @Column(nullable = false)
  private List<Feature> features;
  @ManyToOne(optional = false)
  @JoinColumn(name = "theatre_id", referencedColumnName = "id")
  private Theatre theatre;
}

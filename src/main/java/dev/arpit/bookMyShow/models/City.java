package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.CityStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_city")
public class City extends BaseModel {
  @Column(nullable = false)
  private String name;
  @ToString.Exclude
  @OneToMany(mappedBy = "city")
  private List<Theatre> theatres;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private CityStatus status;
}

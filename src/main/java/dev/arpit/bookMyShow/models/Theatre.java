package dev.arpit.bookMyShow.models;


import dev.arpit.bookMyShow.models.constants.TheatreStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_theatre")
public class Theatre extends BaseModel {
  @Column(nullable = false)
  private String name;
  @Column(nullable = false)
  private String landmark;
  @ToString.Exclude
  @OneToMany(mappedBy = "theatre")
  private List<Screen> screens;
  @ManyToOne(optional = false)
  @JoinColumn(name = "city_id", referencedColumnName = "id")
  private City city;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TheatreStatus status;
}

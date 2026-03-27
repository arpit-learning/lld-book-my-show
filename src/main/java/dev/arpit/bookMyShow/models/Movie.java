package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.Feature;
import dev.arpit.bookMyShow.models.constants.MovieStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_movie")
public class Movie extends BaseModel {
  @Column(nullable = false)
  private String name;
  @Column(nullable = false)
  private String description;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private MovieStatus status;
  @Enumerated(EnumType.ORDINAL)
  @ElementCollection
  @Column(nullable = false)
  private List<Feature> features;
}

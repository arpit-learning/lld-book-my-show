package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.Feature;
import dev.arpit.bookMyShow.models.constants.ShowStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_show")
public class Show extends BaseModel {
  @Column(nullable = false)
  private LocalDateTime startTime;
  @Column(nullable = false)
  private LocalDateTime endTime;
  @ManyToOne
  @JoinColumn(name = "screen_id", referencedColumnName = "id")
  private Screen screen;
  @ManyToOne
  @JoinColumn(name = "movie_id", referencedColumnName = "id")
  private Movie movie;
  @Enumerated(EnumType.ORDINAL)
  @ElementCollection
  @Column(nullable = false)
  private List<Feature> features;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private ShowStatus status;
}

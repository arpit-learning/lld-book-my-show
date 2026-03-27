package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.UserType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_user")
public class User extends BaseModel {
  @Column(nullable = false)
  private String name;
  @Column(nullable = false)
  private String email;
  @Column(nullable = false)
  private String mobile;
  @Column(nullable = false)
  private String password;
  @Enumerated
  @Column(nullable = false)
  private UserType type;
}

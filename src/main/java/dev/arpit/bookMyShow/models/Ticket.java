package dev.arpit.bookMyShow.models;

import dev.arpit.bookMyShow.models.constants.TicketStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "bms_ticket")
public class Ticket extends BaseModel {
  @Column(nullable = false, unique = true)
  private String uniqueCode;
  @ManyToOne(optional = false)
  @JoinColumn(name = "show_id", referencedColumnName = "id")
  private Show show;
  @OneToMany
  @ToString.Exclude
  @JoinColumn(name = "ticket_id", referencedColumnName = "id")
  private List<Seat> seats;
  @Column(nullable = false)
  private LocalDateTime timeOfBooking;
  @ManyToOne(optional = false)
  @JoinColumn(name = "user_id", referencedColumnName = "id")
  private User user;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TicketStatus status;
  @OneToOne(optional = false)
  private Payment payment;
}

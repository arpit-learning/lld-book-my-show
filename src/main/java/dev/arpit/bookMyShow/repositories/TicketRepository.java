package dev.arpit.bookMyShow.repositories;

import dev.arpit.bookMyShow.models.Ticket;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<@NonNull Ticket, @NonNull Long> {
}

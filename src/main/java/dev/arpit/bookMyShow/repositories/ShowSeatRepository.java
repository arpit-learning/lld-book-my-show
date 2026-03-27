package dev.arpit.bookMyShow.repositories;

import dev.arpit.bookMyShow.models.ShowSeat;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowSeatRepository extends JpaRepository<@NonNull ShowSeat, @NonNull Long> {
}

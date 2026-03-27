package dev.arpit.bookMyShow.repositories;

import dev.arpit.bookMyShow.models.Show;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowRepository extends JpaRepository<@NonNull Show, @NonNull Long> {
}

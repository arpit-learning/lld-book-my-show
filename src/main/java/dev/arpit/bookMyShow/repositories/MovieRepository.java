package dev.arpit.bookMyShow.repositories;

import dev.arpit.bookMyShow.models.Movie;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<@NonNull Movie, @NonNull Long> {
}

package dev.arpit.bookMyShow.repositories;

import dev.arpit.bookMyShow.models.ShowSeatTypePricing;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowSeatTypePricingRepository extends JpaRepository<@NonNull ShowSeatTypePricing, @NonNull Long> {
}

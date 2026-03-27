package dev.arpit.bookMyShow.services;

import dev.arpit.bookMyShow.models.Show;
import dev.arpit.bookMyShow.models.ShowSeatTypePricing;
import dev.arpit.bookMyShow.models.constants.SeatType;
import dev.arpit.bookMyShow.repositories.ShowSeatTypePricingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShowSeatTypePricingService implements IShowSeatTypePricingService {
  @Autowired
  private ShowSeatTypePricingRepository showSeatTypePricingRepository;

  @Override
  public ShowSeatTypePricing createShowSeatPricing (Show show, SeatType seatType, double price) {
    ShowSeatTypePricing showSeatTypePricing = new ShowSeatTypePricing(
        show,
        seatType,
        price
    );

    return showSeatTypePricingRepository.save(showSeatTypePricing);
  }
}

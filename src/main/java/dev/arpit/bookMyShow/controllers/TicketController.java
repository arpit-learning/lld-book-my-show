package dev.arpit.bookMyShow.controllers;

import dev.arpit.bookMyShow.dtos.*;
import dev.arpit.bookMyShow.exceptions.BaseException;
import dev.arpit.bookMyShow.mappers.TicketDTOs;
import dev.arpit.bookMyShow.models.Show;
import dev.arpit.bookMyShow.models.ShowSeat;
import dev.arpit.bookMyShow.models.Ticket;
import dev.arpit.bookMyShow.models.User;
import dev.arpit.bookMyShow.services.IShowSeatService;
import dev.arpit.bookMyShow.services.IShowService;
import dev.arpit.bookMyShow.services.ITicketService;
import dev.arpit.bookMyShow.services.IUserService;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TicketController implements ITicketController {
  @Autowired
  private ITicketService iTicketService;
  @Autowired
  private IShowSeatService iShowSeatService;
  @Autowired
  private IShowService iShowService;
  @Autowired
  private IUserService iUserService;

  @Override
  @PostMapping(Endpoints.v1BookTicket)
  public ResponseEntity<@NonNull ResponseDto<BookTicketResponseDTO>> bookTicket(BookTicketRequestDTO requestDTO) {
    ResponseDto<BookTicketResponseDTO> responseDTO = new ResponseDto<>();

    try {
      long showId = requestDTO.getShowId();
      List<Long> showSeatIds = requestDTO.getShowSeatIds();
      long userId = requestDTO.getUserId();

      List<ShowSeat> showSeats = new ArrayList<>();
      for(Long showSeatId: showSeatIds) {
        showSeats.add(iShowSeatService.findById(showSeatId));
      }
      User user = this.iUserService.findById(userId);
      Show show = this.iShowService.findById(showId);

      Ticket ticket = iTicketService.bookTicket(show, showSeats, user);
      responseDTO.setData(
          TicketDTOs.getBookTicketResponseDto(ticket)
      );
      responseDTO.setMeta(
          new MetaDataDto(
              ResponseCode.ECOM_SUCCESS_200,
              "Ticket booked successfully",
              "Ticket booked successfully",
              null,
              null
          )
      );

      return ResponseEntity.ok(responseDTO);
    } catch(BaseException e) {
      responseDTO.setMeta(
          new MetaDataDto(
              e.getCode(),
              e.getMessage(),
              e.getDisplayMessage(),
              null,
              null
          )
      );

      ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
      return bodyBuilder.body(responseDTO);
    }
  }
}

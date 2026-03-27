package dev.arpit.bookMyShow.controllers;

import dev.arpit.bookMyShow.dtos.BookTicketRequestDTO;
import dev.arpit.bookMyShow.dtos.BookTicketResponseDTO;
import dev.arpit.bookMyShow.dtos.ResponseDto;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;


public interface ITicketController {
  ResponseEntity<@NonNull ResponseDto<BookTicketResponseDTO>> bookTicket(BookTicketRequestDTO requestDTO);
}

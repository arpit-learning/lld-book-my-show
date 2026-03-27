package dev.arpit.bookMyShow.controllers;

import dev.arpit.bookMyShow.dtos.CreateShowRequestDTO;
import dev.arpit.bookMyShow.dtos.CreateShowResponseDTO;
import dev.arpit.bookMyShow.dtos.ResponseDto;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

public interface IShowController {
  ResponseEntity<@NonNull ResponseDto<CreateShowResponseDTO>> createShow(CreateShowRequestDTO requestDTO);
}

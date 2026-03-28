package dev.arpit.bookMyShow.controllers;

import dev.arpit.bookMyShow.dtos.*;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;

public interface IUserController {
  ResponseEntity<@NonNull ResponseDto<SignupResponseDto>> signup(SignupRequestDto requestDTO);
  ResponseEntity<@NonNull ResponseDto<LoginResponseDto>> login(LoginRequestDto requestDto);
}

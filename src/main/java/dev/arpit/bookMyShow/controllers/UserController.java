package dev.arpit.bookMyShow.controllers;

import dev.arpit.bookMyShow.dtos.*;
import dev.arpit.bookMyShow.exceptions.BaseException;
import dev.arpit.bookMyShow.mappers.UserDTOs;
import dev.arpit.bookMyShow.models.User;
import dev.arpit.bookMyShow.services.IUserService;
import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController implements IUserController {

  private final IUserService iUserService;

  public UserController (IUserService iUserService) {this.iUserService = iUserService;}

  @Override
  @PostMapping(Endpoints.v1Signup)
  public ResponseEntity<@NonNull ResponseDto<SignupResponseDto>> signup(SignupRequestDto requestDTO) {
    ResponseDto<SignupResponseDto> responseDTO = new ResponseDto<>();

    try {
      String name = requestDTO.getName();
      String email = requestDTO.getEmail();
      String password = requestDTO.getPassword();
      User user = iUserService.signup(name, email, password);
      responseDTO.setData(
          UserDTOs.getSignupResponseDTO(user)
      );
      responseDTO.setMeta(
          new MetaDataDto(
              ResponseCode.ECOM_SUCCESS_200,
              "User with email " + email + " signed up successfully",
              "user signed up successfully",
              null,
              null
          )
      );

      return ResponseEntity.ok(responseDTO);
    } catch (BaseException e) {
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

  @Override
  @PostMapping(Endpoints.v1Login)
  public ResponseEntity<@NonNull ResponseDto<LoginResponseDto>> login(LoginRequestDto requestDto) {
    ResponseDto<LoginResponseDto> responseDto = new ResponseDto<>();

    try {
      String email = requestDto.getEmail();
      String password = requestDto.getPassword();
      boolean res = iUserService.login(email, password);
      responseDto.setData(UserDTOs.getLoginResponseDto(res));
      responseDto.setMeta(
          new MetaDataDto(
              ResponseCode.ECOM_SUCCESS_200,
              "User with email " + email + " logged in successfully",
              "User logged in successfully",
              null,
              null
          )
      );

      return ResponseEntity.ok(responseDto);
    } catch (BaseException e) {
      responseDto.setMeta(
          new MetaDataDto(
              e.getCode(),
              e.getMessage(),
              e.getDisplayMessage(),
              null,
              null
          )
      );

      ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.badRequest();
      return bodyBuilder.body(responseDto);
    }
  }

}

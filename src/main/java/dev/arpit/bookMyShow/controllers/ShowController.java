package dev.arpit.bookMyShow.controllers;

import dev.arpit.bookMyShow.dtos.*;
import dev.arpit.bookMyShow.exceptions.BaseException;
import dev.arpit.bookMyShow.exceptions.InvalidCreateShowRequestDtoException;
import dev.arpit.bookMyShow.mappers.ShowDTOs;
import dev.arpit.bookMyShow.models.*;
import dev.arpit.bookMyShow.services.*;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class ShowController implements IShowController {
  @Autowired
  private IShowService iShowService;
  @Autowired
  private IUserService iUserService;
  @Autowired
  private IMovieService iMovieService;
  @Autowired
  private IScreenService iScreenService;

  @Override
  @PostMapping(Endpoints.v1Shows)
  public ResponseEntity<@NonNull ResponseDto<CreateShowResponseDTO>> createShow(CreateShowRequestDTO requestDTO) {
    ResponseDto<CreateShowResponseDTO> responseDTO = new ResponseDto<>();

    try {
      doValidations(requestDTO);
      long userId = requestDTO.getUserId();
      long movieId = requestDTO.getMovieId();
      long screenId = requestDTO.getScreenId();
      LocalDateTime startTime = requestDTO.getStartTime();
      LocalDateTime endTime = requestDTO.getEndTime();
      List<SeatTypePricePair> pricingConfig = requestDTO.getPricingConfig();
      List<String> features = requestDTO.getFeatures();

      User user = iUserService.findById(userId);
      Movie movie = iMovieService.findById(movieId);
      Screen screen = iScreenService.findById(screenId);
      Show show = iShowService.createShow(user, movie, screen, startTime, endTime, pricingConfig, features);
      responseDTO.setData(
          ShowDTOs.getCreateShowResponseDTO(show)
      );
      responseDTO.setMeta(
          new MetaDataDto(
              ResponseCode.ECOM_SUCCESS_200,
              "show created successfully",
              "show created successfully",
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

  private void doValidations(CreateShowRequestDTO requestDTO) throws InvalidCreateShowRequestDtoException {
    Long userId = requestDTO.getUserId();
    Long movieId = requestDTO.getMovieId();
    Long screenId = requestDTO.getScreenId();
    LocalDateTime startTime = requestDTO.getStartTime();
    LocalDateTime endTime = requestDTO.getEndTime();
    List<SeatTypePricePair> pricingConfig = requestDTO.getPricingConfig();

    if(userId == null || userId == 0L) {
        throw new InvalidCreateShowRequestDtoException(
            ResponseCode.ECOM_FAILURE_400,
            "User ID is required",
            "User ID is required"
        );
    }
    if(movieId == null || movieId == 0L) {
        throw new InvalidCreateShowRequestDtoException(
            ResponseCode.ECOM_FAILURE_400,
            "Movie ID is required",
            "Movie ID is required"
        );
    }
    if(screenId == null || screenId == 0L) {
        throw new InvalidCreateShowRequestDtoException(
            ResponseCode.ECOM_FAILURE_400,
            "Screen ID is required",
            "Screen ID is required"
        );
    }
    if(startTime == null) {
        throw new InvalidCreateShowRequestDtoException(
            ResponseCode.ECOM_FAILURE_400,
            "Start Time is required",
            "Start Time is required"
        );
    }
    if(endTime == null) {
        throw new InvalidCreateShowRequestDtoException(
            ResponseCode.ECOM_FAILURE_400,
            "End Time is required",
            "End Time is required"
        );
    }
    if(pricingConfig == null || pricingConfig.isEmpty()) {
        throw new InvalidCreateShowRequestDtoException(
            ResponseCode.ECOM_FAILURE_400,
            "Pricing Config is required",
            "Pricing Config is required"
        );
    }
  }
}

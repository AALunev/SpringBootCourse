package dev.lunev.reservation;

import java.time.LocalDateTime;

public record ErrorResponseDto(//data transfer object
        String message,
        String detailedMessage, //errorMessage
        LocalDateTime errorTime
){

}

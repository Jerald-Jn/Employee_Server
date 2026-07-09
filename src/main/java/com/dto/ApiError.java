package com.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class ApiError {

    private int status;
    private String message;
    private LocalDateTime timestamp;
}

package com.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class TaskRequest {
  @NotBlank(message = "is required, ")
  private String title;

  @NotBlank(message = "is required, ")
  private String description;

  @NotNull(message = "is required, ")
  private String priority;

  @NotNull(message = "is required, ")
  private String status;
}

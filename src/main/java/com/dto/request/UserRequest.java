package com.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequest {
    @NotBlank
    String username;
    @NotBlank
    String password;
    @NotBlank
    String email;
    String role;
}

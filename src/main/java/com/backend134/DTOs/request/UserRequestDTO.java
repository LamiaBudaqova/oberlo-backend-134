package com.backend134.DTOs.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class UserRequestDTO {
    private String name;
    private String phoneNumber;
    private String email;
    private String description;
}

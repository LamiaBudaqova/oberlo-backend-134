package com.backend134.DTOs.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModelResponseDTO {
    private long id;
    private String modelsName;
}
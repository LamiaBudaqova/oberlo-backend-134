package com.backend134.service;


import com.backend134.DTOs.request.ModelRequestDto;
import com.backend134.DTOs.response.ModelResponseDTO;

import java.util.List;

public interface IModelService {
    ModelResponseDTO createModel (ModelRequestDto modelRequestDto);
    ModelResponseDTO updateModel(Long id, ModelRequestDto modelRequestDto);
    ModelResponseDTO getModelbyId(Long id);
    void  deleteModel(Long id);
    List<ModelResponseDTO> getAllModels();
}
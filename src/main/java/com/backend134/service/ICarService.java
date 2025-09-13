package com.backend134.service;


import com.backend134.DTOs.request.CarRequestDTO;
import com.backend134.DTOs.response.CarResponseDTO;

import java.util.List;

public interface ICarService {
    CarResponseDTO createCar (CarRequestDTO carRequestDto);
    CarResponseDTO updateCar(Long id, CarRequestDTO carRequestDto);
    CarResponseDTO getCarbyId(Long id);
    void  deleteCar(Long id);
    List<CarResponseDTO> getAllCars();
    List<CarResponseDTO> getCarsByModels(Long modelId);//modele gore cagirma
    List<CarResponseDTO> getCarsByYear(Integer year);
}

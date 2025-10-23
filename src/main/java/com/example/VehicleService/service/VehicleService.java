package com.example.VehicleService.service;

import com.example.VehicleService.model.Vehicle;
import com.example.VehicleService.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository VehicleRepository;

    public List<Vehicle> getVehiclesByYear(int year) {
        return VehicleRepository.findByServiceYear(year);
    }

    public String getVehicleTypeByServiceId(Long serviceId) {
        return VehicleRepository.findVehicleTypeByServiceId(serviceId);
    }

    public void deleteVehiclesByYear(int year) {
        VehicleRepository.deleteByServiceYear(year);
    }
}

package com.example.VehicleService.controller;

import com.example.VehicleService.model.Vehicle;
import com.example.VehicleService.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // 1️⃣ Get all vehicles serviced in a specific year
    @GetMapping("/year/{year}")
    public ResponseEntity<List<Vehicle>> getVehiclesByYear(@PathVariable int year) {
        List<Vehicle> vehicles = vehicleService.getVehiclesByYear(year);
        if (vehicles.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(vehicles);
    }

    // 2️⃣ Get vehicle type by service ID
    @GetMapping("/{service_id}/type")
    public ResponseEntity<String> getVehicleType(@PathVariable Long service_id) {
        String type = vehicleService.getVehicleTypeByServiceId(service_id);
        if (type == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(type);
    }

    // 3️⃣ Delete all vehicle records for a specific year
    @DeleteMapping("/year/{service_year}")
    public ResponseEntity<String> deleteVehiclesByYear(@PathVariable int service_year) {
        vehicleService.deleteVehiclesByYear(service_year);
        return ResponseEntity.ok("All vehicle records for year " + service_year + " deleted successfully.");
    }
    
}

package com.example.VehicleService.repository;

import com.example.VehicleService.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;


@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // 1. Find vehicles by service year
    List<Vehicle> findByServiceYear(int serviceYear);

    // 2. Retrieve only vehicle type by service ID
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    String findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    // 3. Delete all vehicles by service year
    @Transactional
    void deleteByServiceYear(int serviceYear);

    
}

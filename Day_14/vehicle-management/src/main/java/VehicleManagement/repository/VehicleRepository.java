package VehicleManagement.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import VehicleManagement.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

  boolean existsByRegistrationNumberIgnoreCase(String registrationNumber);

  boolean existsByRegistrationNumberIgnoreCaseAndVehicleIdNot(
      String registrationNumber, Integer vehicleId);

  List<Vehicle> findByBrandContainingIgnoreCase(String brand);

  List<Vehicle> findByFuelTypeIgnoreCase(String fuelType);

  List<Vehicle> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
}

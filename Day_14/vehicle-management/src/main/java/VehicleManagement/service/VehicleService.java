package VehicleManagement.service;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import VehicleManagement.entity.Vehicle;
import VehicleManagement.repository.VehicleRepository;

@Service
public class VehicleService {

  private final VehicleRepository vehicleRepository;

  public VehicleService(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }

  public Vehicle addVehicle(Vehicle vehicle) {
    validateVehicle(vehicle);

    String registration = vehicle.getRegistrationNumber().trim().toUpperCase();
    if (vehicleRepository.existsByRegistrationNumberIgnoreCase(registration)) {
      throw new ResponseStatusException(
          HttpStatus.CONFLICT, "Registration number already exists");
    }

    vehicle.setRegistrationNumber(registration);
    return vehicleRepository.save(vehicle);
  }

  public List<Vehicle> getAllVehicles() {
    return vehicleRepository.findAll();
  }

  public Vehicle getVehicleById(Integer id) {
    return vehicleRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Vehicle not found with id: " + id));
  }

  public Vehicle updateVehicle(Integer id, Vehicle updatedVehicle) {
    validateVehicle(updatedVehicle);

    Vehicle existingVehicle = getVehicleById(id);
    String registration = updatedVehicle.getRegistrationNumber().trim().toUpperCase();

    if (vehicleRepository.existsByRegistrationNumberIgnoreCaseAndVehicleIdNot(registration, id)) {
      throw new ResponseStatusException(
          HttpStatus.CONFLICT, "Registration number already belongs to another vehicle");
    }

    existingVehicle.setBrand(updatedVehicle.getBrand().trim());
    existingVehicle.setModel(updatedVehicle.getModel().trim());
    existingVehicle.setVehicleType(updatedVehicle.getVehicleType());
    existingVehicle.setFuelType(updatedVehicle.getFuelType());
    existingVehicle.setManufacturingYear(updatedVehicle.getManufacturingYear());
    existingVehicle.setPrice(updatedVehicle.getPrice());
    existingVehicle.setRegistrationNumber(registration);

    return vehicleRepository.save(existingVehicle);
  }

  public void deleteVehicle(Integer id) {
    Vehicle vehicle = getVehicleById(id);
    vehicleRepository.delete(vehicle);
  }

  public List<Vehicle> searchByBrand(String brand) {
    return vehicleRepository.findByBrandContainingIgnoreCase(brand);
  }

  public List<Vehicle> filterByFuelType(String fuelType) {
    return vehicleRepository.findByFuelTypeIgnoreCase(fuelType);
  }

  public List<Vehicle> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
    if (minPrice.compareTo(maxPrice) > 0) {
      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST, "Minimum price cannot exceed maximum price");
    }
    return vehicleRepository.findByPriceBetween(minPrice, maxPrice);
  }

  private void validateVehicle(Vehicle vehicle) {
    if (vehicle.getBrand() == null || vehicle.getBrand().isBlank()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Brand is required");
    }
    if (vehicle.getModel() == null || vehicle.getModel().isBlank()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Model is required");
    }
    if (vehicle.getRegistrationNumber() == null || vehicle.getRegistrationNumber().isBlank()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Registration number is required");
    }
    if (vehicle.getManufacturingYear() == null
        || vehicle.getManufacturingYear() > Year.now().getValue()) {
      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST, "Manufacturing year is required and cannot be in the future");
    }
    if (vehicle.getPrice() == null || vehicle.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST, "Price must be greater than zero");
    }
  }
}

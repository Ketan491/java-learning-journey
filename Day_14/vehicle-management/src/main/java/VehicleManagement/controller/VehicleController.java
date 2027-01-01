package VehicleManagement.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import VehicleManagement.entity.Vehicle;
import VehicleManagement.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

  private final VehicleService vehicleService;

  public VehicleController(VehicleService vehicleService) {
    this.vehicleService = vehicleService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
    return vehicleService.addVehicle(vehicle);
  }

  @GetMapping
  public List<Vehicle> getAllVehicles() {
    return vehicleService.getAllVehicles();
  }

  @GetMapping("/{id}")
  public Vehicle getVehicleById(@PathVariable Integer id) {
    return vehicleService.getVehicleById(id);
  }

  @PutMapping("/{id}")
  public Vehicle updateVehicle(
      @PathVariable Integer id,
      @RequestBody Vehicle vehicle) {
    return vehicleService.updateVehicle(id, vehicle);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteVehicle(@PathVariable Integer id) {
    vehicleService.deleteVehicle(id);
  }

  @GetMapping("/search")
  public List<Vehicle> searchByBrand(@RequestParam String brand) {
    return vehicleService.searchByBrand(brand);
  }

  @GetMapping("/fuel/{fuelType}")
  public List<Vehicle> filterByFuelType(@PathVariable String fuelType) {
    return vehicleService.filterByFuelType(fuelType);
  }

  @GetMapping("/price-range")
  public List<Vehicle> findByPriceRange(
      @RequestParam BigDecimal minPrice,
      @RequestParam BigDecimal maxPrice) {
    return vehicleService.findByPriceRange(minPrice, maxPrice);
  }
}

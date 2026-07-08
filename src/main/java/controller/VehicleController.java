package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vinoth.vehicle_service_management.Vehicle;

import service.VehicleService;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

	@Autowired
	private VehicleService vehicleService;

	@PostMapping
	public Vehicle saveVehicle(@RequestBody Vehicle vehicle) {
		return vehicleService.saveVehicle(vehicle);
	}

	@GetMapping
	public List<Vehicle> getAllVehicles() {
		return vehicleService.getAllVehicles();
	}

	@GetMapping("/{vid}")
	public Vehicle getVehicleById(@PathVariable int vid) {
		return vehicleService.getVehicleById(vid);
	}

	@PutMapping
	public Vehicle updateVehicle(@RequestBody Vehicle vehicle) {
		return vehicleService.updateVehicle(vehicle);
	}

	@DeleteMapping("/{vid}")
	public String deleteVehicle(@PathVariable int vid) {
		return vehicleService.deleteVehicle(vid);
	}

}
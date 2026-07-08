package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinoth.vehicle_service_management.Vehicle;

import repository.VehicleRepository;

@Service
public class VehicleService {

	@Autowired
	private VehicleRepository vehicleRepository;

	// Save Vehicle
	public Vehicle saveVehicle(Vehicle vehicle) {
		return vehicleRepository.save(vehicle);
	}

	// Get All Vehicles
	public List<Vehicle> getAllVehicles() {
		return vehicleRepository.findAll();
	}

	// Get Vehicle By Id
	public Vehicle getVehicleById(int vid) {
		return vehicleRepository.findById(vid).orElse(null);
	}

	// Update Vehicle
	public Vehicle updateVehicle(Vehicle vehicle) {
		return vehicleRepository.save(vehicle);
	}

	// Delete Vehicle
	public String deleteVehicle(int vid) {
		vehicleRepository.deleteById(vid);
		return "Vehicle Deleted Successfully";
	}

}
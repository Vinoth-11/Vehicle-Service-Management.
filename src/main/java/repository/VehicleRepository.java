package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinoth.vehicle_service_management.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer>{

}
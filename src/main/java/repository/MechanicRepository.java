package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinoth.vehicle_service_management.Mechanic;

public interface MechanicRepository extends JpaRepository<Mechanic, Integer> {

}
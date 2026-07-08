package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinoth.vehicle_service_management.ServiceDetails;

public interface ServiceDetailsRepository extends JpaRepository<ServiceDetails, Integer> {

}
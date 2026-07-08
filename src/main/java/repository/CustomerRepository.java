package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinoth.vehicle_service_management.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
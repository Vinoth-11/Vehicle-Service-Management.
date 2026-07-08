package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinoth.vehicle_service_management.ServiceRecord;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecord,Integer>{

}
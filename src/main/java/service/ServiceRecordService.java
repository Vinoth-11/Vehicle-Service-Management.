package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinoth.vehicle_service_management.ServiceRecord;

import repository.ServiceRecordRepository;

@Service
public class ServiceRecordService {

	@Autowired
	private ServiceRecordRepository repository;

	public ServiceRecord save(ServiceRecord record) {
		return repository.save(record);
	}

	public List<ServiceRecord> getAll() {
		return repository.findAll();
	}

	public ServiceRecord getById(int rid) {
		return repository.findById(rid).orElse(null);
	}

	public ServiceRecord update(ServiceRecord record) {
		return repository.save(record);
	}

	public String delete(int rid) {
		repository.deleteById(rid);
		return "Service Record Deleted Successfully";
	}
}
package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinoth.vehicle_service_management.ServiceDetails;

import repository.ServiceDetailsRepository;

@Service
public class ServiceDetailsService {

    @Autowired
    private ServiceDetailsRepository repository;

    public ServiceDetails saveService(ServiceDetails service) {
        return repository.save(service);
    }

    public List<ServiceDetails> getAllServices() {
        return repository.findAll();
    }

    public ServiceDetails getServiceById(int sid) {
        return repository.findById(sid).orElse(null);
    }

    public ServiceDetails updateService(ServiceDetails service) {
        return repository.save(service);
    }

    public String deleteService(int sid) {
        repository.deleteById(sid);
        return "Service Deleted Successfully";
    }
}
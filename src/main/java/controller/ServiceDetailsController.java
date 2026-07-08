package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vinoth.vehicle_service_management.ServiceDetails;

import service.ServiceDetailsService;

@RestController
@RequestMapping("/service")
public class ServiceDetailsController {

    @Autowired
    private ServiceDetailsService service;

    @PostMapping
    public ServiceDetails saveService(@RequestBody ServiceDetails s) {
        return service.saveService(s);
    }

    @GetMapping
    public List<ServiceDetails> getAllServices() {
        return service.getAllServices();
    }

    @GetMapping("/{sid}")
    public ServiceDetails getServiceById(@PathVariable int sid) {
        return service.getServiceById(sid);
    }

    @PutMapping
    public ServiceDetails updateService(@RequestBody ServiceDetails s) {
        return service.updateService(s);
    }

    @DeleteMapping("/{sid}")
    public String deleteService(@PathVariable int sid) {
        return service.deleteService(sid);
    }
}
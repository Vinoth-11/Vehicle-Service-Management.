package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vinoth.vehicle_service_management.ServiceRecord;

import service.ServiceRecordService;

@RestController
@RequestMapping("/record")
public class ServiceRecordController {

	@Autowired
	private ServiceRecordService service;

	@PostMapping
	public ServiceRecord save(@RequestBody ServiceRecord record) {
		return service.save(record);
	}

	@GetMapping
	public List<ServiceRecord> getAll() {
		return service.getAll();
	}

	@GetMapping("/{rid}")
	public ServiceRecord getById(@PathVariable int rid) {
		return service.getById(rid);
	}

	@PutMapping
	public ServiceRecord update(@RequestBody ServiceRecord record) {
		return service.update(record);
	}

	@DeleteMapping("/{rid}")
	public String delete(@PathVariable int rid) {
		return service.delete(rid);
	}
}
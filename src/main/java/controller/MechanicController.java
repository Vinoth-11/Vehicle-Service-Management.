package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vinoth.vehicle_service_management.Mechanic;

import service.MechanicService;

@RestController
@RequestMapping("/mechanic")
public class MechanicController {

    @Autowired
    private MechanicService mechanicService;

    @PostMapping
    public Mechanic saveMechanic(@RequestBody Mechanic mechanic) {
        return mechanicService.saveMechanic(mechanic);
    }

    @GetMapping
    public List<Mechanic> getAllMechanics() {
        return mechanicService.getAllMechanics();
    }

    @GetMapping("/{mid}")
    public Mechanic getMechanicById(@PathVariable int mid) {
        return mechanicService.getMechanicById(mid);
    }

    @PutMapping
    public Mechanic updateMechanic(@RequestBody Mechanic mechanic) {
        return mechanicService.updateMechanic(mechanic);
    }

    @DeleteMapping("/{mid}")
    public String deleteMechanic(@PathVariable int mid) {
        return mechanicService.deleteMechanic(mid);
    }
}
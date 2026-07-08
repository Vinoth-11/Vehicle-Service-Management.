package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinoth.vehicle_service_management.Mechanic;

import repository.MechanicRepository;

@Service
public class MechanicService {

    @Autowired
    private MechanicRepository mechanicRepository;

    public Mechanic saveMechanic(Mechanic mechanic) {
        return mechanicRepository.save(mechanic);
    }

    public List<Mechanic> getAllMechanics() {
        return mechanicRepository.findAll();
    }

    public Mechanic getMechanicById(int mid) {
        return mechanicRepository.findById(mid).orElse(null);
    }

    public Mechanic updateMechanic(Mechanic mechanic) {
        return mechanicRepository.save(mechanic);
    }

    public String deleteMechanic(int mid) {
        mechanicRepository.deleteById(mid);
        return "Mechanic Deleted Successfully";
    }
}
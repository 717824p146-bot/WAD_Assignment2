package com.vehicle.service;

import com.vehicle.model.Vehicle;
import com.vehicle.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {
	@Autowired
	private VehicleRepository repo;

	public Vehicle addVehicle(Vehicle v) {
		return repo.save(v);
	}

	public List<Vehicle> getAllVehicles() {
		return repo.findAll();
	}

	public Vehicle getVehicleById(int id) {
		return repo.findById(id).orElse(null);
	}

	public Vehicle updateVehicle(int id, Vehicle v) {
		v.setId(id);
		return repo.save(v);
	}

	public void deleteVehicle(int id) {
		repo.deleteById(id);
	}
}
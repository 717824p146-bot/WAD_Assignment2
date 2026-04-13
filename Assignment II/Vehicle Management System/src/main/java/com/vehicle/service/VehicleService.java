package com.vehicle.service;

import com.vehicle.model.Vehicle;
import java.util.List;

public interface VehicleService {
	Vehicle addVehicle(Vehicle v);

	List<Vehicle> getAllVehicles();

	Vehicle getVehicleById(int id);

	Vehicle updateVehicle(int id, Vehicle v);

	void deleteVehicle(int id);
}
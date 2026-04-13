package com.vehicle.controller;

import com.vehicle.model.Vehicle;
import com.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class VehicleController {
	@Autowired
	private VehicleService service;

	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/add")
	public String addPage() {
		return "add_vehicle";
	}

	@PostMapping("/save")
	public String saveVehicle(@ModelAttribute Vehicle vehicle) {
		service.addVehicle(vehicle);
		return "redirect:/view";
	}

	@GetMapping("/view")
	public String viewVehicles(Model model) {
		model.addAttribute("vehicles", service.getAllVehicles());
		return "view_vehicles";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		service.deleteVehicle(id);
		return "redirect:/view";
	}

	@GetMapping("/edit/{id}")
	public String edit(@PathVariable int id, Model model) {
		model.addAttribute("vehicle", service.getVehicleById(id));
		return "update_vehicle";
	}

	@PostMapping("/update")
	public String update(@ModelAttribute Vehicle v) {
		service.updateVehicle(v.getId(), v);
		return "redirect:/view";
	}
}
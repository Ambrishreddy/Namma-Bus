package com.nammabus.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nammabus.model.Bus;
import com.nammabus.service.BusService;

@RestController
@RequestMapping("/buses")
public class BusController {
		@Autowired
		private BusService service;
		

	    // 1️⃣ Add a new bus
	    @PostMapping
	    public Bus addBus(@RequestBody Bus bus) {
	        return service.addBus(bus);
	    }

	    // 2️⃣ Get all buses
	    @GetMapping
	    public List<Bus> getAllBuses() {
	        return service.getAllBuses();
	    }

	    // 3️⃣ Get bus by ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Bus> getBusById(@PathVariable Long id) {
	        Optional<Bus> busOpt = service.getBusById(id);
	        return busOpt.map(ResponseEntity::ok)
	                     .orElse(ResponseEntity.notFound().build());
	    }

	    // 4️⃣ Delete bus by ID
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteBus(@PathVariable Long id) {
	    	service.deleteBus(id);
	        return ResponseEntity.ok().build();
	    }

	    // 5️⃣ Find buses by source and destination
	    @GetMapping("/search")
	    public List<Bus> findBusesByRoute(@RequestParam String source, @RequestParam String destination) {
	        return service.findBusesByRoute(source, destination);
	    }
}

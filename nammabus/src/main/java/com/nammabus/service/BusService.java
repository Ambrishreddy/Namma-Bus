package com.nammabus.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nammabus.model.Bus;
import com.nammabus.repository.BusRepository;

import org.springframework.data.jpa.repository.JpaRepository;

@Service
public class BusService {
	@Autowired
	private BusRepository repository;
	
	public Bus addBus(Bus bus) {
		return repository.save(bus);
	}
	
	public List<Bus> getAllBuses() {
        return repository.findAll();
    }
	
	public Optional<Bus> getBusById(Long busId) {
        return repository.findById(busId);
    }

    // Delete bus by ID
    public void deleteBus(Long busId) {
    	repository.deleteById(busId);
    }

    // Optional: find buses by source and destination
    public List<Bus> findBusesByRoute(String source, String destination) {
        return repository.findAll()
                .stream()
                .filter(bus -> bus.getSource().equalsIgnoreCase(source)
                            && bus.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());
        
        //or use :  return repository.findBySourceIgnoreCaseAndDestinationIgnoreCase(source, destination);
    }
    
}

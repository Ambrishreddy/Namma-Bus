package com.nammabus.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nammabus.model.Bus;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long>{

	
}

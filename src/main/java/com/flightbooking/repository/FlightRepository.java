package com.flightbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flightbooking.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Integer> {
	//Fetch Flight by Source and Destination
	List<Flight> getFlightsBySourceAndDestination(String source,String destination);
	//Fetch Flight by Airline
	@Query("Select f from Flight f where f.airline=?1")
	List<Flight> getFlightsByAirLine(String airline);
}

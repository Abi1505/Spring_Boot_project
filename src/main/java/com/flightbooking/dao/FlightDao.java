package com.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.flightbooking.entity.Flight;
import com.flightbooking.exception.NoRecordAvailableException;
import com.flightbooking.repository.FlightRepository;
@Repository
public class FlightDao {
	@Autowired
	FlightRepository flightRepository;
	public Flight addFlight(Flight flight)
	{
		return flightRepository.save(flight);
	}
	public List<Flight> addAllFlights(List<Flight> flights)
	{
		return flightRepository.saveAll(flights);
	}
	public List<Flight> getAllFlights(List<Flight> flights)
	{
		return flightRepository.findAll();
	}
	public Optional<Flight> getFlightById(@PathVariable Integer id)
	{
		return flightRepository.findById(id);
	}
	public List<Flight> getFlightsBySourceAndDestination(@PathVariable String source,@PathVariable String destination)
	{
		return flightRepository.getFlightsBySourceAndDestination(source, destination);
	}
	public List<Flight> getFlightsByAirLine(@PathVariable String airline)
	{
		return flightRepository.getFlightsByAirLine(airline);
	}
	public Flight updateFlight(Flight flight)
	{
		return flightRepository.save(flight);
	}
	public void deleteFlight(Integer id)
	{
		flightRepository.deleteById(id);
	}
	public Page<Flight> getFlightsByPaginationAndSorting(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String field)
	{
		Page<Flight> flight = flightRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).ascending()));
		if(!flight.isEmpty())
		{
			return flight;
		}
		else {
			throw new NoRecordAvailableException("No Record Found");
		}	
	}
}

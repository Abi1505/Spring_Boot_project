package com.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.flightbooking.dao.FlightDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Flight;
import com.flightbooking.exception.IdNotFoundException;
import com.flightbooking.exception.NoRecordAvailableException;
@Service
public class FlightService {
	@Autowired
	FlightDao flightDao;
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight)
	{
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		response.setStatuscode(HttpStatus.CREATED.value());
		response.setMessage("Flight Record Saved");
		response.setData(flightDao.addFlight(flight));
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Flight>>> addAllFlights(@RequestBody List<Flight> flights)
	{
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		response.setStatuscode(HttpStatus.CREATED.value());
		response.setMessage("Flight Record Saved");
		response.setData(flightDao.addAllFlights(flights));
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(@RequestBody List<Flight> flights)
	{
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		response.setStatuscode(HttpStatus.OK.value());
		response.setMessage("All Flight Record Displayed");
		response.setData(flightDao.getAllFlights(flights));
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Integer id)
	{
		Optional<Flight> opt = flightDao.getFlightById(id);
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		if(opt.isPresent()) {
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record Found");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.FOUND);
		}
		else {
			throw new IdNotFoundException("Given Record "+id+"not Fround");
		}
	}
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(@PathVariable String source,@PathVariable String destination) {
		List<Flight> flights = flightDao.getFlightsBySourceAndDestination(source, destination);
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		if(!flights.isEmpty())
		{
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Flight Record with Source "+source +" and Detination " + destination +" is Fetched");
			response.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("Record is Not Found");
		}		
	}
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirLine(@PathVariable String airline)
	{
		List<Flight> flights = flightDao.getFlightsByAirLine(airline);
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		if(!flights.isEmpty())
		{
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Flight Record with AirLine "+airline+" is Fetched");
			response.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("Record is Not Found");
		}
	}
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight)
	{
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		if(flight.getId() == null)
		{
			throw new NoRecordAvailableException("Record Not Found");
		}
		Optional<Flight> opt = flightDao.getFlightById(flight.getId());
		if(opt.isPresent())
		{
			response.setStatuscode(HttpStatus.OK.value());
			response.setMessage("Record updated");
			response.setData(flightDao.updateFlight(flight));
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Record not Found");
		}
	}
	public ResponseEntity<ResponseStructure<String>> deleteFlight(@PathVariable Integer id)
	{
		Optional<Flight> opt = flightDao.getFlightById(id);
		ResponseStructure<String> response = new ResponseStructure<String>();
		if(opt.isPresent())
		{
			flightDao.deleteFlight(id);
			response.setStatuscode(HttpStatus.OK.value());
			response.setMessage("Record Deleted");
			response.setData("Success");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Record not Found");
		}
	}
	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightsByPaginationAndSorting(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String field)
	{
		Page<Flight> flightPage = flightDao.getFlightsByPaginationAndSorting(pageNumber, pageSize, field);
		ResponseStructure<Page<Flight>> response = new ResponseStructure<Page<Flight>>();
		response.setStatuscode(HttpStatus.OK.value());
		response.setMessage("Flights fetched successfully with pagination and sorting");
		response.setData(flightPage);
		return new ResponseEntity<ResponseStructure<Page<Flight>>>(response,HttpStatus.OK);
	}
}

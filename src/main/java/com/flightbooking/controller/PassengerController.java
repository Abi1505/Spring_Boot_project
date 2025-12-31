package com.flightbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Passenger;
import com.flightbooking.service.PassengerService;

@RestController
@RequestMapping("/passenger")
public class PassengerController {
	@Autowired
	PassengerService passengerService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(@RequestBody Passenger passenger)
	{
		return passengerService.addPassenger(passenger);
	}
	@PostMapping("/All")
	public ResponseEntity<ResponseStructure<List<Passenger>>> addAllPassenger(@RequestBody List<Passenger> passenger)
	{
		return passengerService.addAllPassenger(passenger);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(@RequestBody List<Passenger> passengers)
	{
		return passengerService.getAllPassenger(passengers);
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(@PathVariable Integer id)
	{
		return passengerService.getPassengerById(id);
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(@RequestBody Passenger passenger)
	{
		return passengerService.updatePassenger(passenger);
	}
	@GetMapping("/contact/{contactNo}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNo(@PathVariable Long contactNo)
	{
		return passengerService.getPassengerByContactNo(contactNo);
	}
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPasgetPassengerByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field)
	{
		return passengerService.getPassengerByPaginationAndSorting(pageNumber, pageSize, field);
	}
}	
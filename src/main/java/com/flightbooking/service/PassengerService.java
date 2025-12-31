package com.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.PassengerDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Passenger;
import com.flightbooking.exception.IdNotFoundException;
import com.flightbooking.exception.NoRecordAvailableException;

@Service
public class PassengerService {
	@Autowired
	private PassengerDao passengerDao;
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Passenger passenger)
	{
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		
		response.setStatuscode(HttpStatus.CREATED.value());
		response.setMessage("Record Added");
		response.setData(passengerDao.addPassenger(passenger));
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Passenger>>> addAllPassenger(List<Passenger> passengers)
	{
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		
		response.setStatuscode(HttpStatus.CREATED.value());
		response.setMessage("Record Added");
		response.setData(passengerDao.addAllPassengers(passengers));
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(List<Passenger> passengers)
	{
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		response.setStatuscode(HttpStatus.FOUND.value());
		response.setMessage("All Record Found");
		response.setData(passengerDao.getAllPassenger(passengers));
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.FOUND);
	}
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Integer id)
	{
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		Optional<Passenger> opt = passengerDao.getPassengerById(id);
		if(opt.isPresent())
		{
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record for given "+id+" is Found");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.FOUND);
		}
		else {
			throw new IdNotFoundException("Give ID : "+id+" is not Found");
		}
	}
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Passenger passenger)
	{
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		Optional<Passenger> opt = passengerDao.getPassengerById(passenger.getId());
		if(passenger.getId() == null)
		{
			throw new IdNotFoundException("Id must be there to Update");
		}
		if(opt.isPresent())
		{
			response.setStatuscode(HttpStatus.OK.value());
			response.setMessage("Record Updated");
			response.setData(passengerDao.updatePassenger(passenger));
			return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Record not Found");
		}
	}
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNo(Long contactNo)
	{
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		List<Passenger> passengers = passengerDao.getPassengerByContactNo(contactNo);
		if(!passengers.isEmpty())
		{
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record for given "+contactNo+" is Found");
			response.setData(passengers);
			
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("Record not Found");
		}
	}
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(int pageNumber,int pagesize,String field)
	{
		ResponseStructure<Page<Passenger>> response = new ResponseStructure<Page<Passenger>>();
		Page<Passenger> passenger = passengerDao.getPassengerByPaginationAndSorting(pageNumber, pagesize, field);
		response.setStatuscode(HttpStatus.OK.value());
		response.setMessage("Passenger Record Retrived");
		response.setData(passenger);
		
		return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response,HttpStatus.OK);
	}
}

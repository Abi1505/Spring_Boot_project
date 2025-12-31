package com.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Passenger;
import com.flightbooking.exception.NoRecordAvailableException;
import com.flightbooking.repository.PassengerRepository;

@Repository
public class PassengerDao {
	@Autowired
	PassengerRepository passengerRepository;
	public Passenger addPassenger(Passenger passenger) 
	{
		return passengerRepository.save(passenger);
	}
	public List<Passenger> addAllPassengers(List<Passenger> passengers)
	{
		return passengerRepository.saveAll(passengers);
	}
	public List<Passenger> getAllPassenger(List<Passenger> passenger)
	{
		return passengerRepository.findAll();
	}
	public Optional<Passenger> getPassengerById(Integer id)
	{
		return passengerRepository.findById(id);
	}
	public Passenger updatePassenger(Passenger passenger)
	{
		return passengerRepository.save(passenger);
	}
	public List<Passenger> getPassengerByContactNo(Long contactNo)
	{
		return passengerRepository.getPassengerByContactNo(contactNo);
	}
	public Page<Passenger> getPassengerByPaginationAndSorting(int pageNumber,int pageSize,String field)
	{
		Page<Passenger> passenger = passengerRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field)));
		if(!passenger.isEmpty())
		{
			return passenger;
		}
		else {
			throw new NoRecordAvailableException("No Record Found");
		}
	}
}

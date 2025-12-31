package com.flightbooking.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flightbooking.dao.BookingDao;
import com.flightbooking.dao.FlightDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.BookingStatus;
import com.flightbooking.entity.Flight;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.exception.NoRecordAvailableException;

import com.flightbooking.exception.IdNotFoundException;

@Service
public class BookingService {
	@Autowired
	private BookingDao bookingDao;
	@Autowired
	private FlightDao flightDao;
	@Transactional
	public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {
		ResponseStructure<Booking> response = new ResponseStructure<>();

		if (booking.getFlight() == null || booking.getFlight().getId() == null) {
			throw new IdNotFoundException("Flight ID is required to create a booking.");
		}
		Optional<Flight> flightOpt = flightDao.getFlightById(booking.getFlight().getId());
		if (flightOpt.isEmpty()) {
			throw new IdNotFoundException("Flight not found for ID: " + booking.getFlight().getId());
		}

		booking.setFlight(flightOpt.get());
		if(booking.getPassengers() == null || booking.getPassengers().isEmpty())
		{
			throw new NoRecordAvailableException("Passenger is Manditory to perform Booking");
		}
		if (booking.getPassengers() != null && !booking.getPassengers().isEmpty()) {
			for (Passenger passenger : booking.getPassengers()) {
				passenger.setBooking(booking);
			}
		}
		int numberOfPassenger = booking.getPassengers().size();
		double ticketPrice = booking.getFlight().getPrice();
		if(booking.getPayment() == null )
		{
			throw new NoRecordAvailableException("Payment is manditory to perform Booking");
		}
		booking.getPayment().setAmount(numberOfPassenger * ticketPrice);
		booking.getPayment().setPaymentDate(LocalDateTime.now());
		booking.getPayment().setBooking(booking);

		response.setStatuscode(HttpStatus.CREATED.value());
		response.setMessage("Booking created successfully.");
		response.setData(bookingDao.createBooking(booking));

		return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBooking()
	{
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		response.setStatuscode(HttpStatus.FOUND.value());
		response.setMessage("All Records found successfully.");
		response.setData(bookingDao.getAllBooking());

		return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.FOUND);
	}
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(Integer id)
	{
		Optional<Booking> opt = bookingDao.getBookingById(id);
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		if(opt.isPresent())
		{
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Booking Record Found");
			response.setData(opt.get());
			
			return new ResponseEntity<ResponseStructure<Booking>>(response,HttpStatus.FOUND);
		}
		else {
			throw new IdNotFoundException("Record on Given ID "+id+" is not Found");
		}
	}
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Integer id)
	{
		List<Booking> bookings = bookingDao.getBookingByFlightId(id);
		if(!bookings.isEmpty())
		{
			ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record for Flight ID "+id+" is Found");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("No Record found on the given Flight ID :"+id);
		}
	}
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDateTime date)
	{
		List<Booking> bookings = bookingDao.getBookingByDate(date);
		if(!bookings.isEmpty())
		{
			ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record for given Date "+date+" is Found");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("No Record Found on the Given Date : "+date);
		}
	}
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(BookingStatus status)
	{
		List<Booking> bookings = bookingDao.getBookingByStatus(status);
		if(!bookings.isEmpty())
		{
			ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record for given Booking Status "+status+" is Found");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("No Record Found on the Given Booking Status : "+status);
		}
	}
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengerInABookingId(Integer id)
	{
		List<Passenger> passengers = bookingDao.getAllPassengerInABookingId(id);
		if(!passengers.isEmpty())
		{
			ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Passenger record for the Booking ID " + id+ " is Found");
			response.setData(passengers);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("Passenger record for the Booking ID " + id+ " is Found");
		}
	}
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentDetailsOfABooking(Integer id)
	{
		List<Payment> payments = bookingDao.getPaymentDetailsOfABooking(id);
		if(!payments.isEmpty())
		{
			ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Payment record for the Booking ID " + id+ " is Found");
			response.setData(payments);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("Payment record for the Booking ID " + id+ " is Found");
		}
	}
	public ResponseEntity<ResponseStructure<Booking>> updateStatusByBooking(Integer id, BookingStatus status)
	{
		ResponseStructure<Booking> response = new ResponseStructure<>();
		if (id == null) {
			throw new IdNotFoundException("Id of booking must be provided");
		} else {
			Optional<Booking> opt = bookingDao.getBookingById(id);
			if (opt.isPresent()) {
				Booking booking = opt.get();
				booking.setStatus(status);
				response.setStatuscode(HttpStatus.OK.value());
				response.setMessage("The status is updated successfully  based on the given booking id");
				response.setData(bookingDao.updateBookingStatus(booking));
				return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.OK);
			} 
			else {
				throw new NoRecordAvailableException("There is no record with the geiven id");
			}
		}
	}
	public ResponseEntity<ResponseStructure<String>> deleteBooking(Integer id)
	{
		Optional<Booking> opt = bookingDao.getBookingById(id);
		ResponseStructure<String> response = new ResponseStructure<String>();
		if(opt.isPresent())
		{
			bookingDao.deleteBooking(id);
			response.setStatuscode(HttpStatus.OK.value());
			response.setMessage("Given data is deleted");
			response.setData("Success");
			
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Record not found");
		}
	}
	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		ResponseStructure<Page<Booking>> response = new ResponseStructure<Page<Booking>>();
		response.setStatuscode(HttpStatus.OK.value());
		response.setMessage("Booking record is retrieved");
		response.setData(bookingDao.getBookingByPaginationAndSorting(pageNumber, pageSize, field));
		
		return new ResponseEntity<ResponseStructure<Page<Booking>>>(response, HttpStatus.OK);
	}
}

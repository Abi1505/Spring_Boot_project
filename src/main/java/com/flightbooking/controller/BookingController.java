package com.flightbooking.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.BookingStatus;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {
	@Autowired
	BookingService bookingService;
	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking)
	{
		return bookingService.createBooking(booking);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Booking>>> geyAllBooking()
	{
		return bookingService.getAllBooking();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Integer id)
	{
		return bookingService.getBookingById(id);
	}
	@GetMapping("/flight/{id}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(@PathVariable Integer id)
	{
		return bookingService.getBookingByFlightId(id);
	}
	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(@PathVariable LocalDateTime date)
	{
		return bookingService.getBookingByDate(date);
	}
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable BookingStatus status)
	{
		return bookingService.getBookingByStatus(status);
	}
	@GetMapping("/passenger/{id}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengerInABooking(@PathVariable Integer id)
	{
		return bookingService.getAllPassengerInABookingId(id);
	}
	@GetMapping("/payment/{id}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentDetailsOfABooking(@PathVariable Integer id)
	{
		return bookingService.getPaymentDetailsOfABooking(id);
	}
	@PutMapping("/{bookingId}/{status}")
	public ResponseEntity<ResponseStructure<Booking>> updateStatusByBooking(@PathVariable Integer id,@PathVariable BookingStatus status ) {
		return bookingService.updateStatusByBooking(id, status);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBooking(@PathVariable Integer id)
	{
		return bookingService.deleteBooking(id);
	}
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPaginationAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field){
		return bookingService.getBookingByPaginationAndSorting(pageNumber, pageSize, field);
	}
}
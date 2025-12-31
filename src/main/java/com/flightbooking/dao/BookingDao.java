package com.flightbooking.dao;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Booking;
import com.flightbooking.entity.BookingStatus;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.exception.NoRecordAvailableException;
import com.flightbooking.repository.BookingRepository;
@Repository
public class BookingDao {
	@Autowired
	BookingRepository bookingRepository;
	public Booking createBooking(Booking booking)
	{
		return bookingRepository.save(booking);
	}
	public List<Booking> getAllBooking()
	{
		return bookingRepository.findAll();
	}
	public Optional<Booking> getBookingById(Integer id)
	{
		return bookingRepository.findById(id);
	}
	public List<Booking> getBookingByFlightId(Integer id)
	{
		return bookingRepository.getBookingByFlightId(id);
	}
	public List<Booking> getBookingByDate(LocalDateTime date)
	{
		return bookingRepository.getBookingByBookingDate(date);
	}
	public List<Booking> getBookingByStatus(BookingStatus status)
	{
		return bookingRepository.getBookingByStatus(status);
	}
	public List<Passenger> getAllPassengerInABookingId(Integer id)
	{
		return bookingRepository.getAllPassengerInABooking(id);
	}
	public List<Payment> getPaymentDetailsOfABooking(Integer id)
	{
		return bookingRepository.getPaymentDetailsOfABooking(id);
	}
	public Booking updateBookingStatus(Booking booking)
	{
		return bookingRepository.save(booking);
	}
	public void deleteBooking(Integer id)
	{
		bookingRepository.deleteById(id);
	}
	public Page<Booking> getBookingByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field)
	{
		Page<Booking> bookings = bookingRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field)));
		if(!bookings.isEmpty())
		{
			return bookings;
		}
		else 
		{
			throw new NoRecordAvailableException("No Booking Record in DB");
		}
	}
}
package com.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.flightbooking.dao.PaymentDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Payment;
import com.flightbooking.entity.PaymentMode;
import com.flightbooking.entity.PaymentStatus;
import com.flightbooking.exception.IdNotFoundException;
import com.flightbooking.exception.NoRecordAvailableException;

@Service
public class PaymentService {
	@Autowired
	PaymentDao paymentDao;
	public ResponseEntity<ResponseStructure<Payment>> recordPayment(Payment payment)
	{
		ResponseStructure<Payment> response = new ResponseStructure<Payment>();
		response.setStatuscode(HttpStatus.CREATED.value());
		response.setMessage("Payment Coinfirmed");
		response.setData(paymentDao.recordPayment(payment));
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Payment>>> recordAllPayment(List<Payment> payments)
	{
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		response.setStatuscode(HttpStatus.CREATED.value());
		response.setMessage("Payment Coinfirmed");
		response.setData(paymentDao.recordAllPayments(payments));
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(List<Payment> payments)
	{
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		response.setStatuscode(HttpStatus.FOUND.value());
		response.setMessage("All Records Displayed");
		response.setData(paymentDao.getAllPayment());
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.FOUND);
	}
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Integer id)
	{
		Optional<Payment> opt = paymentDao.getPaymentById(id);
		ResponseStructure<Payment> response = new ResponseStructure<Payment>();
		if(opt.isPresent())
		{
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record for the given ID : "+id+" is Found");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.FOUND);
		}
		else {
			throw new IdNotFoundException("Record for the given ID : "+id+" is not Found");
		}
	}
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(PaymentStatus status)
	{
		List<Payment> payments = paymentDao.getPaymentByStatus(status);
		if(!payments.isEmpty())
		{
			ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record for the given status "+status+" is found");
			response.setData(payments);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("Record is Not Found");
		}
	}
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentWhereAmountIsGreaterThanAParticularValue(Double amount)
	{
		List<Payment> payments = paymentDao.getPaymentWhereAmountIsGreaterThanAParticularValue(amount);
		if(!payments.isEmpty())
		{
			ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Records Greater than the given value are displayed");
			response.setData(payments);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("Record is Not Found");
		}
	}
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(PaymentMode mode)
	{
		List<Payment> payments = paymentDao.getPaymentByModeOfTransaction(mode);
		if(!payments.isEmpty())
		{
			ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
			response.setStatuscode(HttpStatus.FOUND.value());
			response.setMessage("Record for the given Mode "+mode+" is found");
			response.setData(payments);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("Record is Not Found");
		}
	}
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(Payment payment)
	{
		ResponseStructure<Payment> response = new ResponseStructure<Payment>();
		Optional<Payment> opt = paymentDao.getPaymentById(payment.getId());
		if(payment.getId() == null)
		{
			throw new IdNotFoundException("Id must to be there to update data");
		}
		if(opt.isPresent())
		{
			response.setStatuscode(HttpStatus.OK.value());
			response.setMessage("Record is Updated");
			response.setData(paymentDao.updatePaymentStatus(payment));
			return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("No Record found");
		}
	}
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPaginationAndSorting(@PathVariable int pageNumber,@PathVariable int pageSize,@PathVariable String field)
	{
		Page<Payment> payment = paymentDao.getPaymentByPaginationAndSorting(pageNumber, pageSize, field);
		ResponseStructure<Page<Payment>> response = new ResponseStructure<Page<Payment>>();
		response.setStatuscode(HttpStatus.OK.value());
		response.setMessage("Payments fetched successfully with pagination and sorting");
		response.setData(payment);
		return new ResponseEntity<ResponseStructure<Page<Payment>>>(response,HttpStatus.OK);
	}
}
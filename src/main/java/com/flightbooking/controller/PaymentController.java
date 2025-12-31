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
import com.flightbooking.entity.Payment;
import com.flightbooking.entity.PaymentMode;
import com.flightbooking.entity.PaymentStatus;
import com.flightbooking.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	@Autowired
	PaymentService paymentService;
	@PostMapping
	public ResponseEntity<ResponseStructure<Payment>> recordPayment(@RequestBody Payment payment)
	{
		return paymentService.recordPayment(payment);
	}
	@PostMapping("/All")
	public ResponseEntity<ResponseStructure<List<Payment>>> recordAllPayment(@RequestBody List<Payment> payment)
	{
		return paymentService.recordAllPayment(payment);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(@RequestBody List<Payment> payment)
	{
		return paymentService.getAllPayment(payment);
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(@PathVariable Integer id)
	{
		return paymentService.getPaymentById(id);
	}
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(@PathVariable PaymentStatus status)
	{
		return paymentService.getPaymentByStatus(status);
	}
	@GetMapping("/amount/{amount}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentWhereAmountIsGreaterThanAParticularValue(@PathVariable Double amount)
	{
		return paymentService.getPaymentWhereAmountIsGreaterThanAParticularValue(amount);
	}
	@GetMapping("/mode/{mode}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(@PathVariable PaymentMode mode)
	{
		return paymentService.getPaymentByModeOfTransaction(mode);
	}
	@PutMapping()
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentByStatus(@RequestBody Payment payment)
	{
		return paymentService.updatePaymentStatus(payment);
	}
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPasgetPassengerByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field)
	{
		return paymentService.getPaymentByPaginationAndSorting(pageNumber, pageSize, field);
	}
}

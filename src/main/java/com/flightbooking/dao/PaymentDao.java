package com.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Payment;
import com.flightbooking.entity.PaymentMode;
import com.flightbooking.entity.PaymentStatus;
import com.flightbooking.exception.NoRecordAvailableException;
import com.flightbooking.repository.PaymentRepository;

@Repository
public class PaymentDao {
	@Autowired
	PaymentRepository paymentRepository;
	public Payment recordPayment(Payment payment)
	{
		return paymentRepository.save(payment);
	}
	public List<Payment> recordAllPayments(List<Payment> payments)
	{
		return paymentRepository.saveAll(payments);
	}
	public List<Payment> getAllPayment()
	{
		return paymentRepository.findAll();
	}
	public Optional<Payment> getPaymentById(Integer id)
	{
		return paymentRepository.findById(id);
	}
	public List<Payment> getPaymentByStatus(PaymentStatus status)
	{
		return paymentRepository.getPaymentByStatus(status);
	}
	public List<Payment> getPaymentWhereAmountIsGreaterThanAParticularValue(Double amount)
	{
		return paymentRepository.getPaymentByAmountIsGreaterThan(amount);
	}
	public List<Payment> getPaymentByModeOfTransaction(PaymentMode mode)
	{
		return paymentRepository.getPaymentByMode(mode);
	}
	public Payment updatePaymentStatus(Payment payment)
	{
		return paymentRepository.save(payment);
	}
	public Page<Payment> getPaymentByPaginationAndSorting(int pageNumber, int pageSize, String field) {
		Page<Payment> payment = paymentRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field)));
		if(!payment.isEmpty())
		{
			return payment;
		}
		else {
			throw new NoRecordAvailableException("No Record Found");
		}
	}
}

package com.flightbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.entity.Payment;
import com.flightbooking.entity.PaymentMode;
import com.flightbooking.entity.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{
	
	List<Payment> getPaymentByStatus(PaymentStatus status);
	
	List<Payment> getPaymentByAmountIsGreaterThan(double amount);
	
	List<Payment> getPaymentByMode(PaymentMode mode);
}
package com.klef.fsad.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.entity.payment;
import com.klef.fsad.repository.PaymentRepository;

@Service
public class paymentServiceImp implements paymentService{
	
	@Autowired
	private PaymentRepository repository;

	@Override
	public String addPayment(payment p) 
	{
		repository.save(p);
		return "Payment Added Successfully";
	}

	@Override
	public List<payment> displayPayments() {
		return repository.findAll();
	}

}

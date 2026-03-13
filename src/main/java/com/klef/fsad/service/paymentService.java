package com.klef.fsad.service;

import java.util.List;

import com.klef.fsad.entity.payment;

public interface paymentService{
	public String addPayment(payment p);
	public List<payment> displayPayments();
}
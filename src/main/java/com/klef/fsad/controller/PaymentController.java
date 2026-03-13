package com.klef.fsad.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.entity.payment;
import com.klef.fsad.service.paymentService;

@RestController
@RequestMapping("paymentapi")
public class PaymentController {
	
	@Autowired
	private paymentService service;
	
	@PostMapping("/add")
	public ResponseEntity<String> addUser(@RequestBody payment p) {
		String output = service.addPayment(p);
		return ResponseEntity.status(201).body(output);
	}
	
	@GetMapping("/displayall")
	public ResponseEntity<List<payment>> displayusers(){
		List<payment> userlist = service.displayPayments();
		return ResponseEntity.ok().body(userlist);
	}
	

}

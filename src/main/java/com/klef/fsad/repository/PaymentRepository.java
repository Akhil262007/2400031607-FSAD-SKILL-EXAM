package com.klef.fsad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.fsad.entity.payment;

@Repository
public interface PaymentRepository extends JpaRepository<payment, Integer>
{

}

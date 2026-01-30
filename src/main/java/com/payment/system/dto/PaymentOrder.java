package com.payment.system.dto;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "payment_orders")
public class PaymentOrder {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "razorpay_order_id", unique = true, nullable = false)
    private String razorpayOrderId;

    @Column(name = "razorpay_payment_id")
    private String razorpayPaymentId;

    @Column(nullable = false)
    private Integer amount; // in paise

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false)
    private String status; 
    // CREATED, PAID, FAILED

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;	

}

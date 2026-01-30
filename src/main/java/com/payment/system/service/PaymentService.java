package com.payment.system.service;

import java.time.LocalDateTime;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.payment.system.dto.CreateOrderRequest;
import com.payment.system.dto.CreateOrderResponse;
import com.payment.system.dto.PaymentOrder;
import com.payment.system.repository.PaymentOrderRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@Service
public class PaymentService {

	    @Value("${razorpay.key.secret}")
	    private String razorpaySecret;
	   
    private final RazorpayClient razorpayClient;

    public PaymentService(RazorpayClient razorpayClient) {
        this.razorpayClient = razorpayClient;
    }
    
    @Autowired
    PaymentOrderRepository paymentOrderRepository;

    public CreateOrderResponse createOrder(CreateOrderRequest request) {

        try {
            int amountInPaise = request.getAmount() * 100;

            JSONObject options = new JSONObject();
            options.put("amount", amountInPaise);
            options.put("currency", "INR");
            options.put("receipt", "rcpt_" + System.currentTimeMillis());

            Order order = razorpayClient.orders.create(options);

            // save to DB
            PaymentOrder paymentOrder = new PaymentOrder();
            paymentOrder.setRazorpayOrderId(order.get("id"));
            paymentOrder.setAmount(order.get("amount"));
            paymentOrder.setCurrency(order.get("currency"));
            paymentOrder.setStatus("CREATED");
            paymentOrder.setCreatedAt(LocalDateTime.now());

            paymentOrderRepository.save(paymentOrder);

            CreateOrderResponse response = new CreateOrderResponse();
            response.setOrderId(order.get("id"));
            response.setAmount(order.get("amount"));
            response.setCurrency(order.get("currency"));
            response.setStatus(order.get("status"));

            return response;

        } catch (RazorpayException e) {
            // Razorpay-specific failure (API, auth, network, etc.)
            throw new RuntimeException("Failed to create Razorpay order", e);
        }
    }



}

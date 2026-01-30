package com.payment.system.service;

import java.nio.charset.StandardCharsets;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;



@Service
public class RazorpayWebhookService {

    @Value("${razorpay.webhook.secret}")
    private String webhookSecret;

    public void processWebhook(String payload, String signature) {

      
        System.out.println(" Razorpay webhook HIT");

       
        verifyWebhookSignature(payload, signature);
        System.out.println(" Webhook signature verified");

       
        JSONObject json = new JSONObject(payload);
        String event = json.getString("event");

        JSONObject paymentEntity = json.getJSONObject("payload")
                .getJSONObject("payment")
                .getJSONObject("entity");

        String orderId = paymentEntity.getString("order_id");
        String paymentId = paymentEntity.getString("id");
        String status = paymentEntity.getString("status");
        int amount = paymentEntity.getInt("amount");

        // 4️⃣ Logs (temporary)
        System.out.println("📦 Webhook Event  : " + event);
        System.out.println("🧾 Order ID       : " + orderId);
        System.out.println("💳 Payment ID     : " + paymentId);
        System.out.println("💰 Amount (paise) : " + amount);
        System.out.println("📌 Status         : " + status);

        // 5️⃣ BUSINESS LOGIC COMES HERE (later)
        // updateOrderStatus(orderId, status, paymentId, amount);
    }

    // ------------------ PRIVATE METHODS ------------------

    private void verifyWebhookSignature(String payload, String razorpaySignature) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec secretKey = new SecretKeySpec(
                    webhookSecret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"
            );

            mac.init(secretKey);

            byte[] rawHmac = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            String generatedSignature = bytesToHex(rawHmac);

            if (!generatedSignature.equals(razorpaySignature)) {
                throw new RuntimeException("Invalid webhook signature");
            }

        } catch (Exception e) {
            throw new RuntimeException("Webhook signature verification failed", e);
        }
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder hex = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            String s = Integer.toHexString(0xff & b);
            if (s.length() == 1) {
                hex.append('0');
            }
            hex.append(s);
        }
        return hex.toString();
    }
}


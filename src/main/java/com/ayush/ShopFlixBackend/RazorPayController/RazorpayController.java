package com.ayush.ShopFlixBackend.RazorPayController;

import com.ayush.ShopFlixBackend.RazorPayDto.PaymentVerificationRequest;
import com.ayush.ShopFlixBackend.RazorPayServices.RazorpayService;
import com.razorpay.Payment;
import com.razorpay.RazorpayClient;
import org.apache.commons.codec.binary.Hex;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class RazorpayController {

    @Autowired
    private RazorpayService service;

    @Value("${razorpay.key_id}")
    private String apiKey;

    @Value("${razorpay.key_secret}")
    private String apiSecret;

    @PostMapping("/create-order")
    public ResponseEntity<String> createOrder(@RequestBody Map<String, Integer> data) {
        Integer amount = data.get("amount");
        if (amount == null || amount <= 0) {
            return ResponseEntity.badRequest().body("{\"error\":\"Amount is required and must be > 0\"}");
        }

        String orderJson = service.createPayment(amount);
        if (orderJson == null) {
            return ResponseEntity.status(500).body("{\"error\":\"Could not create order\"}");
        }

        return ResponseEntity.ok(orderJson);
    }

    @PostMapping("/verify")
    public ResponseEntity<Map<String, String>> verifyPayment(@RequestBody PaymentVerificationRequest request) throws Exception {
        String payload = request.getRazorpay_order_id() + "|" + request.getRazorpay_payment_id();
        String generatedSignature = hmacSha256(payload, apiSecret);

        if (!generatedSignature.equals(request.getRazorpay_signature())) {
            return ResponseEntity.status(400).body(Map.of("error", "Invalid signature"));
        }

        RazorpayClient client = new RazorpayClient(apiKey, apiSecret);
        Payment payment = client.payments.fetch(request.getRazorpay_payment_id());

        String method = payment.get("method");  // e.g., "card", "upi", etc.
        return ResponseEntity.ok(Map.of("method", method));
    }



    // Utility method
    private String hmacSha256(String data, String key) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        mac.init(secretKey);
        byte[] hmacData = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return Hex.encodeHexString(hmacData);
    }

}

package com.ayush.ShopFlixBackend.RazorPayServices;


import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RazorpayService {

    @Value("${razorpay.key_id}")
    private String apiKey;

    @Value("${razorpay.key_secret}")
    private String apiSecrete;

    public String createPayment(int amount){
        try {
            RazorpayClient client = new RazorpayClient(apiKey,apiSecrete);
            JSONObject options = new JSONObject();
            options.put("amount", amount);
            options.put("currency","INR");
            options.put("receipt","txn_"+ System.currentTimeMillis());

            Order order =  client.orders.create(options);
            return order.toString();
        } catch (RazorpayException e) {
            throw new RuntimeException(e);
        }
    }

}

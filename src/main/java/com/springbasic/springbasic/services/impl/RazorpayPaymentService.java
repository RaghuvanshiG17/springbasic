package com.springbasic.springbasic.services.impl;

import com.springbasic.springbasic.services.PaymentService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("razorpay")
@Primary
public class RazorpayPaymentService implements PaymentService {
    @Override
    public String processPayments(double amount) {
        return "Processing payment through Razorpay: " + amount;
    }
}

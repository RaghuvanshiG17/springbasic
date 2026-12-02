package com.springbasic.springbasic.services.impl;

import com.springbasic.springbasic.services.PaymentService;
import org.springframework.stereotype.Service;

@Service("stripe")
public class StripePaymentService implements PaymentService {
    @Override
    public String processPayments(double amount) {
        return "Processing payment through Stripe: " + amount;
    }
}

package com.springbasic.springbasic.services.impl;

import com.springbasic.springbasic.services.PaymentService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("paypal")
@Primary // this is second @Primary annotation to validate that to validate that we can use more the one @Primary annotation of same type bean but here we have restriction spring will get confuse so we have to use @Qualifiers
public class PaypalPaymentService implements PaymentService {

    @Override
    public String processPayments(double amount) {
        return "Processing payment through Paypal: " + amount;
    }
}

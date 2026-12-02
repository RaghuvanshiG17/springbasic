package com.springbasic.springbasic.controller;

import com.springbasic.springbasic.services.PaymentService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v2/payments")
public class PaymentController2 {
    private final PaymentService defaultPaymentService;
    private final PaymentService internationalPaymentService;
    private final PaymentService subscriptionPaymentService;

    public PaymentController2(
            @Qualifier("razorpay") PaymentService paymentService,
            @Qualifier("paypal") PaymentService internationalPaymentService,
            @Qualifier("stripe") PaymentService subscriptionPaymentService
    ) {
        this.defaultPaymentService = paymentService;
        this.internationalPaymentService = internationalPaymentService;
        this.subscriptionPaymentService = subscriptionPaymentService;
    }
    @GetMapping("/defaultPayment")
    public String getDefaultPaymentService() {
        return defaultPaymentService.processPayments(1000);
    }
    @GetMapping("internationalPayment")
    public String getInternationalPaymentService() {
        return internationalPaymentService.processPayments(1000);
    }
    @GetMapping("/subscriptionPayment")
    public String getSubscriptionPaymentService() {
        return subscriptionPaymentService.processPayments(1000);
    }
}


package com.springbasic.springbasic.controller;

import com.springbasic.springbasic.services.PaymentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/primary")
    public String primaryPayment(){
        return "Successfully done by: "+ paymentService.processPayments(1000);

    }
}

package com.session14.ex04.controller;

import com.session14.ex04.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @GetMapping("/pa")
    public String home() {
        return "payment";
    }

    @PostMapping("/pay")
    @ResponseBody
    public String pay(@RequestParam Long orderId, @RequestParam Long walletId) {
        try {
            paymentService.processPayment(orderId, walletId);
            return "Thanh toán thành công";
        } catch (Exception e) {
            return "Thanh toán thất bại: " + e.getMessage();
        }
    }
}
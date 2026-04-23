package com.session14.ex04.controller;

import com.session14.ex04.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.ParameterResolutionDelegate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/cancel")
    public String showCancelPage() {
        return "cancel";
    }

    @PostMapping("/cancel")
    public String cancelOrder(@RequestParam(required = false) Long orderId, Model model) {
        model.addAttribute("orderId", orderId);

        if (orderId == null) {
            model.addAttribute("message", "Vui lòng nhập Order ID");
            return "cancel";
        }

        try {
            orderService.cancelOrder(orderId);
            model.addAttribute("message", "Huỷ đơn thành công!");
        } catch (Exception e) {
            model.addAttribute("message", "Huỷ đơn thất bại: " + e.getMessage());
        }

        return "cancel";
    }
    @GetMapping("/cancel-test")
    @ResponseBody
    public String cancelTest(@RequestParam Long orderId) {
        orderService.cancelOrder(orderId);
        return "Huỷ thành công (test)";
    }

    @Autowired
    private OrderService service;

    @GetMapping("/checkout")
    @ResponseBody
    public String checkout(@RequestParam Long productId) {
        return orderService.checkout(productId);
    }

    @GetMapping("/pay")
    public String pay(@RequestParam Long orderId){
        return service.pay(orderId);
    }
}
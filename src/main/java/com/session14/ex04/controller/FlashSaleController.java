package com.session14.ex04.controller;

import com.session14.ex04.service.FlashSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlashSaleController {
    @Autowired
    private FlashSaleService service;

    @GetMapping("/buy")
    public String buy(@RequestParam Long productId) {
        return service.buy(productId);
    }
}
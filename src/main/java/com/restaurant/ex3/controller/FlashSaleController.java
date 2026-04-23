package com.restaurant.ex3.controller;

import com.restaurant.ex3.service.FlashSaleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flashsale")
public class FlashSaleController {
    private final FlashSaleService flashSaleService;

    public FlashSaleController(FlashSaleService flashSaleService) {
        this.flashSaleService = flashSaleService;
    }

    @PostMapping("/buy/optimistic/{stockId}")
    public String buyOptimistic(@PathVariable Long stockId, @RequestParam String customerName) {
        return flashSaleService.buyNowOptimistic(stockId, customerName);
    }

    @PostMapping("/buy/pessimistic/{stockId}")
    public String buyPessimistic(@PathVariable Long stockId, @RequestParam String customerName) {
        return flashSaleService.buyNowPessimistic(stockId, customerName);
    }
}

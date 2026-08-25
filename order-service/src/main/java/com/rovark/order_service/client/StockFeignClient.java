package com.rovark.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "stock-service", url = "http://localhost:8082/api")
public interface StockFeignClient {

    @GetMapping("/stock/{productId}")
    int checkStock(@PathVariable("productId") String productId);
}
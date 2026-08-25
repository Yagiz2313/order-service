package com.rovark.order_service.controller;

import com.rovark.order_service.annotation.MaxOrderLimit;
import com.rovark.order_service.client.StockFeignClient;
//import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
//@RequiredArgsConstructor
public class OrderController {

    private final StockFeignClient stockFeignClient;
    public OrderController(StockFeignClient stockFeignClient) {
        this.stockFeignClient = stockFeignClient;
    }

    @MaxOrderLimit(10) // Limitimizi burada 10 olarak belirliyoruz
    @PostMapping("/create")
    public String createOrder(@RequestParam String productId, @RequestParam int quantity) {

        // 1. Aşama: AOP arka planda limiti kontrol etti ve onay verdi.

        // 2. Aşama: Feign Client ile 8081 portundaki hayali stok servisine gidiyoruz.
        int currentStock = stockFeignClient.checkStock(productId);
        //int currentStock = 15;

        // 3. Aşama: Stok yeterliyse siparişi tamamlıyoruz.
        if (currentStock >= quantity) {
            return "Sipariş Başarılı! " + quantity + " adet " + productId + " alındı.";
        } else {
            return "Stok yetersiz! Mevcut stok: " + currentStock;
        }
    }
}
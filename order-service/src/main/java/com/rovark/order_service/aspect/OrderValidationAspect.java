package com.rovark.order_service.aspect;

import com.rovark.order_service.annotation.MaxOrderLimit;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OrderValidationAspect {

    @Before("@annotation(limitAnnotation) && args(productId, quantity, ..)")
    public void checkOrderLimit(JoinPoint joinPoint, MaxOrderLimit limitAnnotation, String productId, int quantity) {

        int allowedLimit = limitAnnotation.value();

        System.out.println("AOP Devrede: " + productId + " ürünü için miktar kontrol ediliyor...");

        if (quantity > allowedLimit) {
            throw new IllegalArgumentException("Hata! Tek seferde en fazla " + allowedLimit + " adet sipariş verebilirsiniz. İstenen: " + quantity);
        }
    }
}
package com.rovark.order_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import java.util.Collections;

@SpringBootApplication
@EnableFeignClients // Başka servislere istek atmamızı sağlayacak
@EnableAspectJAutoProxy // Kendi yazdığımız AOP kurallarının araya girmesini sağlayacak
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(OrderServiceApplication.class);
		app.setDefaultProperties(Collections.singletonMap("debug", "true"));
		app.run(args);
	}
}
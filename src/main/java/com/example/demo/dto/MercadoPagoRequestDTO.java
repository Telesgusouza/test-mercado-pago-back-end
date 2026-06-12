package com.example.demo.dto;

public record MercadoPagoRequestDTO(String token, String paymentMethodId, String email, Integer amount) {

}

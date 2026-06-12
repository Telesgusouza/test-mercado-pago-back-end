package com.example.demo.resource;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.MercadoPagoRequestDTO;
import com.example.demo.service.MercadoPagoService;
import com.mercadopago.resources.payment.Payment;
import com.mercadopago.resources.preference.Preference;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping(value = "/v1/api/mercadopago")
public class MercadoPagoController {

	@Autowired
	private MercadoPagoService mercadoPagoService;
	
	@PostMapping
	public ResponseEntity<Preference> payment() throws Exception {
		
		Preference request = mercadoPagoService.createPreference();
		
		return ResponseEntity.ok().body(request);
	}
	
	@PostMapping("/payment/pix")
	public ResponseEntity<String> postMethodNamePix(@RequestBody MercadoPagoRequestDTO data) throws Exception {
		
		String response = this.mercadoPagoService.processPaymentPix(data.token(), data.paymentMethodId(), data.email());			
		
		return ResponseEntity.ok().body(response);
	}
	
	@PostMapping("/payment/{id}")
	public ResponseEntity<Payment> postMethodName(@RequestBody MercadoPagoRequestDTO data, @PathVariable UUID id) throws Exception {
		
		Payment response = this.mercadoPagoService.processPayment(data.token(), data.paymentMethodId(), data.email(), data.amount(),id);			
		
		return ResponseEntity.ok().body(response);
	}
	
}

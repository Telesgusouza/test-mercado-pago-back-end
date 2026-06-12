package com.example.demo.service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;
import com.example.demo.repositories.ProductRepository;
import com.mercadopago.MercadoPagoConfig;
import com.mercadopago.client.payment.PaymentClient;
import com.mercadopago.client.payment.PaymentCreateRequest;
import com.mercadopago.client.payment.PaymentPayerRequest;
import com.mercadopago.client.preference.PreferenceClient;
import com.mercadopago.client.preference.PreferenceItemRequest;
import com.mercadopago.client.preference.PreferenceRequest;
import com.mercadopago.resources.payment.Payment;
import com.mercadopago.resources.preference.Preference;

@Service
public class MercadoPagoService {
	
	@Value("${mercado.pago.token}")
	private String accessToken;
	
	@Autowired
	private ProductRepository productRepository;
	
	
	public Preference createPreference() throws Exception {
		// Configura o Access Token
		MercadoPagoConfig.setAccessToken(accessToken);

		// Cria item da preferência
		PreferenceItemRequest item = PreferenceItemRequest.builder().title("Produto Exemplo").quantity(1)
				.currencyId("BRL").unitPrice(new BigDecimal("1.00")).build();

		// Cria a preferência
		PreferenceRequest preferenceRequest = PreferenceRequest.builder().items(Collections.singletonList(item))
				.build();

		PreferenceClient client = new PreferenceClient();
		Preference preference = client.create(preferenceRequest);

		return preference;
	}
	

	public String processPaymentPix(String token, String paymentMethodId, String email) throws Exception {
        MercadoPagoConfig.setAccessToken(accessToken);

        PaymentClient client = new PaymentClient();

        
      PaymentPayerRequest payer = PaymentPayerRequest
      .builder()
      .email(email)
      .build();
      
      PaymentCreateRequest request = PaymentCreateRequest.builder()
    	        .transactionAmount(new BigDecimal("100.00"))
    	        .description("Produto Exemplo")
    	        .paymentMethodId("pix")
    	        .payer(PaymentPayerRequest.builder()
    	                .email("telesgusouza@gmail.com") // email válido
    	                .build())
    	        .build();

        // Cria o pagamento
        Payment payment = client.create(request);
        
     // Aqui você pega o QR Code
        String qrCode = payment.getPointOfInteraction()
                               .getTransactionData()
                               .getQrCode();
        String qrCodeBase64 = payment.getPointOfInteraction()
                                     .getTransactionData()
                                     .getQrCodeBase64();

        return qrCodeBase64;
    }
	

	public Payment processPayment(String token, String paymentMethodId, String email, Integer amount, UUID id) throws Exception {
		
		Product product = this.productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not find"));
		
		if (amount > product.getAmount()) {
			throw new RuntimeException("Exceeds the existing quantity.");
		}
		
        MercadoPagoConfig.setAccessToken(accessToken);

        PaymentClient client = new PaymentClient();

        
      PaymentPayerRequest payer = PaymentPayerRequest
      .builder()
      .email(email)
      .build();
      

        // Monta a requisição de pagamento
        PaymentCreateRequest request = PaymentCreateRequest.builder()
                .transactionAmount(new BigDecimal(product.getValue()))
                .token(token)
                .description(product.getDescription())
                .installments(1)
                .paymentMethodId(paymentMethodId)
                .payer(payer)
                .build();

        // Cria o pagamento
        Payment payment = client.create(request);
        
        if (payment.getStatus().equalsIgnoreCase("approved")) {
        	product.setAmount(product.getAmount() - amount);
        	this.productRepository.save(product);
        }
        
        return payment; // contém status: approved, rejected, pending
    }
}


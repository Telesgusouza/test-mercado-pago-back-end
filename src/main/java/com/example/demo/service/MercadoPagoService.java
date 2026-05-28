package com.example.demo.service;

import java.math.BigDecimal;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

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
//		public Payment processPayment(String token, String paymentMethodId, String email) throws Exception {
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

//
//        // Monta a requisição de pagamento
//        PaymentCreateRequest request = PaymentCreateRequest.builder()
//                .transactionAmount(new BigDecimal("1.00"))
//                .token(token)
//                .description("Produto Exemplo")
//                .installments(1)
//                .paymentMethodId(paymentMethodId)
//                .payer(payer)
//                .build();

        // Cria o pagamento
        Payment payment = client.create(request);
        
     // Aqui você pega o QR Code
        String qrCode = payment.getPointOfInteraction()
                               .getTransactionData()
                               .getQrCode();
        String qrCodeBase64 = payment.getPointOfInteraction()
                                     .getTransactionData()
                                     .getQrCodeBase64();

//        return payment; // contém status: approved, rejected, pending
        return qrCodeBase64;
    }
	

//	public String processPayment(String token, String paymentMethodId, String email) throws Exception {
		public Payment processPayment(String token, String paymentMethodId, String email) throws Exception {
        MercadoPagoConfig.setAccessToken(accessToken);

        PaymentClient client = new PaymentClient();

        
      PaymentPayerRequest payer = PaymentPayerRequest
      .builder()
      .email(email)
      .build();
      
//      PaymentCreateRequest request = PaymentCreateRequest.builder()
//    	        .transactionAmount(new BigDecimal("100.00"))
//    	        .description("Produto Exemplo")
//    	        .paymentMethodId("pix")
//    	        .payer(PaymentPayerRequest.builder()
//    	                .email("telesgusouza@gmail.com") // email válido
//    	                .build())
//    	        .build();

//
        // Monta a requisição de pagamento
        PaymentCreateRequest request = PaymentCreateRequest.builder()
                .transactionAmount(new BigDecimal("1.00"))
                .token(token)
                .description("Produto Exemplo")
                .installments(1)
                .paymentMethodId(paymentMethodId)
                .payer(payer)
                .build();

        // Cria o pagamento
        Payment payment = client.create(request);
        
        return payment; // contém status: approved, rejected, pending
    }
}


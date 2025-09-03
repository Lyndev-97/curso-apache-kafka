package com.devlyn.payment_service.resources.impl;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devlyn.payment_service.model.Payment;
import com.devlyn.payment_service.resources.PaymentResource;
import com.devlyn.payment_service.service.PaymentService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/payments")
public class PaymentResourceImpl implements PaymentResource{

	/* 
	 * Graças ao @RequiredArgsConstructor do Lombok, será gerado um construtor 
	 * com o parâmetro 'paymentService'. 
	 * O Spring usa esse construtor para injetar a dependência automaticamente, 
	 * dispensando o uso de @Autowired no campo.
	 */
	private final PaymentService paymentService;
	
	@Override
	public ResponseEntity<Payment> payment(Payment payment) {
		paymentService.sendPayment(payment);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	
}

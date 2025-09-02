package com.devlyn.str_producer.services;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class StringProducerService {

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	
	public void sendMessage(String message) {
		log.info("send message {}", message);
		CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send("str-topic", message);
		/*
		future.whenComplete((result, ex) -> {
			
            if (ex == null) {
            	log.info("Mensagem enviada com sucesso para o tópico: {}", result.getRecordMetadata().topic());
            	log.info("Partition {}, Offset {}", result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
            }
            else { log.error("Erro ao enviar a mensagem: {}", ex.getMessage());}
        });
		*/
	}
}

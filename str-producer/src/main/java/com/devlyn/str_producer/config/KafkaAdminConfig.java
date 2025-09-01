package com.devlyn.str_producer.config;

import java.util.HashMap;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Configuration
public class KafkaAdminConfig {

	/*
	@Autowired
	public KafkaProperties properties;
	*/
	
	/* O lombok está criando um construtor através do RequiredArgsConstructor, esse Construtor injeta um
	 KafkaProperties para a variavel properties abaixo.
	 */
	public final KafkaProperties properties;
	
	@Bean
	public KafkaAdmin kafkaAdmin() {
		var configs = new HashMap<String, Object>();
		configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, properties.getBootstrapServers());
		return new KafkaAdmin(configs);
	}
	
	@Bean
	public KafkaAdmin.NewTopics topics(){
		return new KafkaAdmin.NewTopics(
				TopicBuilder.name("str-topic").partitions(2).replicas(1).build()
				);
	}
	
}

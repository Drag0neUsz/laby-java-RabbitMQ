package com.example.KafkaConsumer;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.SpringApplication;
import
		org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.TopicBuilder;
@SpringBootApplication
public class KafkaConsumerApplication {
	public static void main(String[] args) {
		SpringApplication.run(KafkaConsumerApplication.class, args);
	}
	@Bean
	public NewTopic topic() {
		return TopicBuilder.name("topic1")
				.partitions(10)
				.replicas(1)
				.build();
	}
	@KafkaListener(id = "consumer1", topics = "oba")
	public void listen1(String in) {
		System.out.println("Consumer 1: " + in);
	}

	@KafkaListener(id = "consumer2", topics = {"oba", "tylko2"})
	public void listen2(String in) {
		System.out.println("Consumer 2: " + in);
	}
}
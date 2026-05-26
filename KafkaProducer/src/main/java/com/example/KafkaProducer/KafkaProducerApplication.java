package com.example.KafkaProducer;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import
		org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class KafkaProducerApplication {
	private final KafkaTemplate<String, String> template;
	public KafkaProducerApplication(KafkaTemplate<String, String>
											template) {
		this.template = template;
	}

	public static void main(String[] args) {
		SpringApplication.run(KafkaProducerApplication.class, args);
	}
	@Bean
	public NewTopic topic() {
		return TopicBuilder.name("topic1")
				.partitions(10)
				.replicas(1)
				.build();
	}
	@Bean
	public ApplicationRunner runner() {
		return args -> {
			System.out.println("Producer is working");
		};
	}

	@PostMapping("/send")
	public void send(@RequestParam String msg, @RequestParam(defaultValue = "topic1") String topic) {
		template.send(topic, msg);
		System.out.println("Send to " + topic + ": " + msg);
	}
}

package com.example.KafkaProducer;

import org.springframework.web.client.RestTemplate;

public class HttpLoadTester {
    public static void main(String[] args) {
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://localhost:8080/send?msg={msg}&topic={topic}";

        for (int i = 1; i <= 20; i++) {
            String message = "Wiadomosc_nr_" + i;
            String topic = (i % 2 == 0) ? "oba" : "tylko2";

            restTemplate.postForEntity(url, null, String.class, message, topic);

            System.out.println("Wysłano: " + message + " na temat: " + topic);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        for (int i = 1; i <= 10; i++) {
            String message = "Wiadomosc_nr_" + i;
            String topic = (i % 2 == 0) ? "oba" : "tylko2";

            restTemplate.postForEntity(url, null, String.class, message, topic);

            System.out.println("Wysłano: " + message + " na temat: " + topic);

            try {
                Thread.sleep(25);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
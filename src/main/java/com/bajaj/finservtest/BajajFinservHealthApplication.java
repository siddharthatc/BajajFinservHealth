package com.bajaj.finservtest;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class BajajFinservHealthApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(BajajFinservHealthApplication.class, args);
    }

    @Override
    public void run(String... args) {
        RestTemplate restTemplate = new RestTemplate();

        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, Object> body = new HashMap<>();
        body.put("name", "Siddhartha T C");
        body.put("regNo", "PES2UG22CS552");
        body.put("email", "PES2UG22CS552@pesu.pes.edu");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);

        Map<String, Object> res = response.getBody();
        System.out.println("Full Response Map: " + res);

        String webhookUrl = (String) res.get("webhook");
        String accessToken = (String) res.get("accessToken");

        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + accessToken);

        String finalQuery = "SELECT * FROM employees;";

        Map<String, Object> finalBody = new HashMap<>();
        finalBody.put("finalQuery", finalQuery);

        HttpHeaders postHeaders = new HttpHeaders();
        postHeaders.setContentType(MediaType.APPLICATION_JSON);
        postHeaders.setBearerAuth(accessToken);

        HttpEntity<Map<String, Object>> finalEntity = new HttpEntity<>(finalBody, postHeaders);
        ResponseEntity<String> submitResponse = restTemplate.postForEntity(webhookUrl, finalEntity, String.class);

        System.out.println("Submission Response: " + submitResponse.getBody());
    }
}

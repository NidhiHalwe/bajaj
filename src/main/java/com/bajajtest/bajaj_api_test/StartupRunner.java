package src.main.java.com.bajajtest.bajaj_api_test;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class StartupRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        RestTemplate restTemplate = new RestTemplate(); // directly create object

        // Step 2: Generate Webhook
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        Map<String, String> body = new HashMap<>();
        body.put("name", "John Doe");
        body.put("regNo", "REG12347");
        body.put("email", "john@example.com");

        ResponseEntity<Map> response = restTemplate.postForEntity(url, body, Map.class);
        String webhook = (String) response.getBody().get("webhook");
        String token = (String) response.getBody().get("accessToken");

        System.out.println("Webhook: " + webhook);
        System.out.println("Token: " + token);

        // Step 3: Solve SQL & submit (placeholder)
        String finalQuery = "SELECT * FROM your_table;"; // replace with your SQL query

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> submitBody = new HashMap<>();
        submitBody.put("finalQuery", finalQuery);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(submitBody, headers);
        restTemplate.postForEntity(webhook, entity, String.class);

        System.out.println("Solution submitted!");
    }
}

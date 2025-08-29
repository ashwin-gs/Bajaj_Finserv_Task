package com.GSAshwin.webhook.service;

import com.GSAshwin.webhook.dto.WebhookRequest;
import com.GSAshwin.webhook.dto.WebhookResponse;
import com.GSAshwin.webhook.dto.SolutionRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class WebhookClient {
    
    private static final Logger log = LoggerFactory.getLogger(WebhookClient.class);
    private static final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private static final String TEST_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";
    
    private final RestTemplate restTemplate;
    
    @Autowired
    public WebhookClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    /**
     * Generates a webhook by sending POST request to the API
     * @return WebhookResponse containing webhook URL and access token
     */
    public WebhookResponse generateWebhook() {
        try {
            WebhookRequest request = new WebhookRequest("John Doe", "REG12347", "john@example.com");
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);
            
            log.info("Sending webhook generation request to: {}", GENERATE_WEBHOOK_URL);
            ResponseEntity<WebhookResponse> response = restTemplate.exchange(
                GENERATE_WEBHOOK_URL,
                HttpMethod.POST,
                entity,
                WebhookResponse.class
            );
            
            log.info("Webhook generated successfully: {}", response.getBody());
            return response.getBody();
            
        } catch (Exception e) {
            log.error("Error generating webhook: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to generate webhook", e);
        }
    }
    
    /**
     * Submits the SQL solution to the webhook URL
     * @param webhookUrl The webhook URL to submit to
     * @param accessToken JWT token for authorization
     * @param sqlQuery The SQL query solution
     */
    public void submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        try {
            SolutionRequest request = new SolutionRequest(sqlQuery);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", accessToken);
            
            HttpEntity<SolutionRequest> entity = new HttpEntity<>(request, headers);
            
            log.info("Submitting solution to webhook: {}", webhookUrl);
            ResponseEntity<String> response = restTemplate.exchange(
                webhookUrl,
                HttpMethod.POST,
                entity,
                String.class
            );
            
            log.info("Solution submitted successfully. Response: {}", response.getBody());
            
        } catch (Exception e) {
            log.error("Error submitting solution: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to submit solution", e);
        }
    }
}

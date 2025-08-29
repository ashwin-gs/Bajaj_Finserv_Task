package com.GSAshwin.webhook;

import com.GSAshwin.webhook.dto.WebhookResponse;
import com.GSAshwin.webhook.service.SqlProblemSolver;
import com.GSAshwin.webhook.service.WebhookClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ChallengeService {
    
    private static final Logger log = LoggerFactory.getLogger(ChallengeService.class);
    
    private final WebhookClient webhookClient;
    private final SqlProblemSolver sqlProblemSolver;
    
    @Autowired
    public ChallengeService(WebhookClient webhookClient, SqlProblemSolver sqlProblemSolver) {
        this.webhookClient = webhookClient;
        this.sqlProblemSolver = sqlProblemSolver;
    }
    
    public void execute() {
        try {
            log.info("Starting Bajaj Finserv Health Challenge...");
            
            // Step 1: Generate webhook
            log.info("Step 1: Generating webhook...");
            WebhookResponse webhookResponse = webhookClient.generateWebhook();
            
            if (webhookResponse == null || webhookResponse.getWebhook() == null || webhookResponse.getAccessToken() == null) {
                throw new RuntimeException("Invalid webhook response received");
            }
            
            log.info("Webhook generated successfully. URL: {}, Token: {}", 
                    webhookResponse.getWebhook(), 
                    webhookResponse.getAccessToken().substring(0, Math.min(20, webhookResponse.getAccessToken().length())) + "...");
            
            // Step 2: Solve SQL problem based on registration number
            log.info("Step 2: Solving SQL problem...");
            String registrationNumber = "REG12347"; // From the webhook request
            String sqlSolution = sqlProblemSolver.solveSqlProblem(registrationNumber);
            
            log.info("SQL problem solved. Solution: {}", sqlSolution);
            
            // Step 3: Submit solution to webhook
            log.info("Step 3: Submitting solution to webhook...");
            webhookClient.submitSolution(
                webhookResponse.getWebhook(),
                webhookResponse.getAccessToken(),
                sqlSolution
            );
            
            log.info("Challenge completed successfully!");
            
        } catch (Exception e) {
            log.error("Error executing challenge: {}", e.getMessage(), e);
            throw new RuntimeException("Challenge execution failed", e);
        }
    }
}

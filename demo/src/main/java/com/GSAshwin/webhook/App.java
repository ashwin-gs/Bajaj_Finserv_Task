package com.GSAshwin.webhook;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.GSAshwin.webhook"})
public class App implements ApplicationRunner {
    
    private static final Logger log = LoggerFactory.getLogger(App.class);
    private final ChallengeService challengeService;

    public App(ChallengeService challengeService) {
        this.challengeService = challengeService;
    }

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @Override
    public void run(ApplicationArguments args) {
        log.info("Starting Bajaj Finserv Health auto-webhook SQL submitter...");
        challengeService.execute();
        log.info("Finished.");
    }
}
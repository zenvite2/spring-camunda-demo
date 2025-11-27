package com.demo.config;

import io.camunda.zeebe.client.ZeebeClient;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class CamundaConfiguration {

    private final ZeebeClient zeebeClient;

    @PostConstruct
    public void deployProcessAndCreateWorkers() {
        try {
            // Deploy the simple process
            log.info("📦 Deploying simple-demo-process BPMN model...");

            zeebeClient.newDeployResourceCommand()
                    .addResourceFromClasspath("simple-demo-process.bpmn")
                    .send()
                    .join();

            log.info("✅ Camunda process deployment completed successfully");
        } catch (Exception e) {
            log.error("❌ Failed to configure Camunda: {}", e.getMessage(), e);
        }
    }
}
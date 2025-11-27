package com.demo.service;

import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class SimpleCamundaService {

    private final ZeebeClient zeebeClient;

    public Long startSimpleProcess(Map<String, Object> variables) {
        try {
            if (variables == null) {
                variables = new HashMap<>();
            }

            log.info("🔄 [SIMPLE] Starting simple demo process with variables: {}", variables);

            ProcessInstanceEvent event = zeebeClient
                    .newCreateInstanceCommand()
                    .bpmnProcessId("simple-demo-process")
                    .latestVersion()
                    .variables(variables)
                    .send()
                    .join();

            log.info("✅ [SIMPLE] Process started successfully with instance key: {}", event.getProcessInstanceKey());
            
            return event.getProcessInstanceKey();

        } catch (Exception e) {
            log.error("❌ [SIMPLE] Failed to start process: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to start simple process", e);
        }
    }

    public Long startProcessWithMessage(String message) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("message", message);
        variables.put("timestamp", System.currentTimeMillis());
        
        return startSimpleProcess(variables);
    }
}
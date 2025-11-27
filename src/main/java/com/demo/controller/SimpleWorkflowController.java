package com.demo.controller;

import com.demo.service.SimpleCamundaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/workflow")
@RequiredArgsConstructor
public class SimpleWorkflowController {

    private final SimpleCamundaService simpleCamundaService;

    @PostMapping("/start")
    public ResponseEntity<Map<String, Object>> startWorkflow(@RequestBody(required = false) Map<String, Object> variables) {
        try {
            Long processInstanceKey = simpleCamundaService.startSimpleProcess(variables);
            
            Map<String, Object> response = new HashMap<>();
            response.put("processInstanceKey", processInstanceKey);
            response.put("message", "Simple demo process started successfully");
            response.put("status", "STARTED");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            errorResponse.put("status", "ERROR");
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @PostMapping("/start-with-message")
    public ResponseEntity<Map<String, Object>> startWorkflowWithMessage(@RequestBody Map<String, String> request) {
        try {
            String message = request.get("message");
            if (message == null || message.trim().isEmpty()) {
                message = "Hello from Simple Camunda Demo!";
            }
            
            Long processInstanceKey = simpleCamundaService.startProcessWithMessage(message);
            
            Map<String, Object> response = new HashMap<>();
            response.put("processInstanceKey", processInstanceKey);
            response.put("message", "Process started with message: " + message);
            response.put("status", "STARTED");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            errorResponse.put("status", "ERROR");
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "healthy");
        response.put("message", "Simple Camunda workflow service is running");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> info() {
        Map<String, String> response = new HashMap<>();
        response.put("service", "Simple Camunda Demo");
        response.put("version", "1.0.0");
        response.put("endpoints", Map.of(
            "POST /api/workflow/start", "Start workflow with optional variables",
            "POST /api/workflow/start-with-message", "Start workflow with message",
            "GET /api/workflow/health", "Health check"
        ).toString());
        return ResponseEntity.ok(response);
    }
}
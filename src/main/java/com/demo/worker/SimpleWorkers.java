package com.demo.worker;

import io.camunda.zeebe.spring.client.annotation.JobWorker;
import io.camunda.zeebe.client.api.response.ActivatedJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class SimpleWorkers {

    @JobWorker(type = "start-process", name = "receive-order-worker")
    public Map<String, Object> startProcess(final ActivatedJob job) {

        log.info("🚀 [WORKER] Starting process: {}", job.getKey());

        Map<String, Object> variables = job.getVariablesAsMap();
        log.info("📥 Input variables: {}", variables);

        Map<String, Object> output = new HashMap<>(variables);
        output.put("started", true);
        output.put("startedAt", System.currentTimeMillis());
        output.put("status", "PROCESSING");

        log.info("📤 Output variables: {}", output);

        log.info("✅ [WORKER] Process started successfully");
        return output; // Spring automatically completes the job with these variables
    }

    @JobWorker(type = "complete-process", name = "validate-order-worker")
    public Map<String, Object> completeProcess(final ActivatedJob job) {

        log.info("🏁 [WORKER] Completing process: {}", job.getKey());

        Map<String, Object> variables = job.getVariablesAsMap();
        log.info("📥 Input variables: {}", variables);

        Map<String, Object> output = new HashMap<>(variables);
        output.put("completed", true);
        output.put("completedAt", System.currentTimeMillis());
        output.put("status", "COMPLETED");

        log.info("📤 Output variables: {}", output);

        log.info("✅ [WORKER] Process completed successfully");
        return output;
    }
}

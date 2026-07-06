package com.poc.newrelic;

import com.newrelic.api.agent.NewRelic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @PostMapping("/simulate")
    public String simulateTransaction(@RequestParam("duration") long durationMs) {
        String bucketCategory = getDurationBucket(durationMs);
        String metricName = "Custom/TransactionDuration/" + bucketCategory;
        
        // This increments the bucket counter in memory. Zero sampling occurs.
        NewRelic.incrementCounter(metricName);
        
        return "Recorded " + durationMs + "ms into " + metricName + "\n";
    }

    private String getDurationBucket(long durationMs) {
        if (durationMs <= 100) return "<=100ms";
        if (durationMs <= 200) return "100-200ms";
        if (durationMs <= 300) return "200-300ms";
        if (durationMs <= 400) return "300-400ms";
        if (durationMs <= 500) return "400-500ms";
        if (durationMs <= 1000) return "500ms-1s";
        if (durationMs <= 2000) return "1s-2s";
        if (durationMs <= 3000) return "2s-3s";
        if (durationMs <= 4000) return "3s-4s";
        return ">4s";
    }
}
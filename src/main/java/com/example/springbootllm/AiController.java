package com.example.springbootllm;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@RequestMapping("/api/ai")
@RestController
public class AiController {

    private GeminiService geminiService;

    public AiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }


    @GetMapping("{question}")
    public ResponseEntity<String> recomendation(@PathVariable String question) {
        return ResponseEntity.ok(geminiService.getAnswer(question));
    }

    @GetMapping("/logsSummary")
    public ResponseEntity<String> summarizeLogs() throws IOException {
        // Read log file (your sample data)
        String logs = Files.readString(
                Paths.get("src/main/resources/logs/app-logs.txt")
        ); // Or ClassPathResource + getInputStream()

        // Gemini prompt
        String prompt = "Summarize these application logs, highlighting key events, errors, patterns, and potential issues:\n\n" + logs;

        prompt = "Read this log file:"+ logs + " 1. Summarize key events. 2. Predict future logs (e.g., next sprint actions).";
        // Call Gemini API
        String summary = geminiService.generateLogSummary(prompt);

        prompt = "Predict Future Action Items from this : "+summary;
        String finalSummary = geminiService.generateLogSummary(prompt);

        return ResponseEntity.ok(finalSummary);
    }
}

package com.example.springbootllm;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeminiService {

    //private final ChatClient chatClient;
     Client client = new Client();

    public String getAnswer(String question) {

       /* String response = chatClient
                .prompt()
                .user(question)
                .call()
                .content();*/

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3-flash-preview",
                        question,
                        null);

        log.info("Response from Gemini: {}", response);
        return response.text();
    }

    public String generateLogSummary(String prompt) {
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3-flash-preview",
                        prompt,
                        null);

        log.info("Response from Gemini AI model: {}", response);
        return response.text();
    }
}

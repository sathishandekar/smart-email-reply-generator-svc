package com.email.writer.service;

import com.email.writer.dto.EmailRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Service
public class EmailWriterService {

    @Value("${gemini.api.url}")
    private String genimiApiUrl;

    @Value("${gemini.api.key}")
    private String genimiApikey;

    private final WebClient webClient;

    @Autowired
    public EmailWriterService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://jsonplaceholder.typicode.com")
                .build(); }


    public String generateEmailResponse(EmailRequest emailRequest) {

        // build prompt
        String prompt = buildPrompt(emailRequest);
        //craft request
        Map<String, Object> requestBody = Map.of(
                "contents", new Object[]{
                        Map.of("parts", new Object[]{
                                        Map.of("text", prompt)
                                }
                        )
                }
        );
        //send request
        String response = webClient.post()
                .uri(genimiApiUrl)
                .header("Content-Type", "application/json")
                .header("x-goog-api-key", genimiApikey)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();
        //extract response
         return extractResponse(response);

    }


    public String buildPrompt(EmailRequest emailRequest){
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Generate a professional email reply for the following email content. Please do not provide subject line ");
        if(emailRequest.getTone() != null && !emailRequest.getTone().isEmpty()){
            stringBuilder.append("Consider the tone as").append(emailRequest.getTone());
        }
        stringBuilder.append("The email content: ").append(emailRequest.getEmailContent());
        return stringBuilder.toString();
    }

    public String extractResponse(String response){
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(response);
        return rootNode.path("candidates")
                .get(0)
                .path("content")
                .path("parts")
                .get(0)
                .path("text")
                .toString();
    }
}

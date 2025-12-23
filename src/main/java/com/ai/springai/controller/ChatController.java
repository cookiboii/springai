package com.ai.springai.controller;

import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatModel;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RequestMapping("/api")
@RestController
@CrossOrigin(origins = "*")
public class ChatController {


  private final VertexAiGeminiChatModel vertexAiGeminiChatModel;

    public ChatController( VertexAiGeminiChatModel vertexAiGeminiChatModel) {

        this.vertexAiGeminiChatModel = vertexAiGeminiChatModel;
    }
    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody String message) {
        Map<String, String> responses = new HashMap<>();
        String prompt = """
                당신은 따뜻하고 섬세한 감성을 지닌 에세이 작가입니다.
                사용자가 제시한 주제에 대해 위로와 공감이 되는 감성적인 에세이를 한 편 작성해주세요.
                문체는 부드럽고 서정적이어야 하며, 독자에게 여운을 줄 수 있어야 합니다.
                
                주제: %s
                """.formatted(message);

        String vertexAiGeminiResponse = vertexAiGeminiChatModel.call(prompt);
        responses.put("vertexai(gemini) 응답", vertexAiGeminiResponse);
        return responses;

    }


    }
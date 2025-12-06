package com.ai.springai.controller;

import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatModel;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RequestMapping("/api")
@RestController
public class ChatController {


  private final VertexAiGeminiChatModel vertexAiGeminiChatModel;

    public ChatController( VertexAiGeminiChatModel vertexAiGeminiChatModel) {

        this.vertexAiGeminiChatModel = vertexAiGeminiChatModel;
    }
    @GetMapping("/chat")
    public Map<String, String> chat(@RequestBody String message) {
        Map<String, String> responses = new HashMap<>();


        String vertexAiGeminiResponse = vertexAiGeminiChatModel.call(message);
        responses.put("vertexai(gemini) 응답", vertexAiGeminiResponse);
        return responses;

    }


    }
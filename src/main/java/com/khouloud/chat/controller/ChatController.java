package com.khouloud.chat.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.khouloud.chat.dto.*;
import com.khouloud.chat.service.ChatService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ChatController {
	
	
	private final ChatService service;
	public ChatController(ChatService service){
		this.service =service;
	}
 
    @PostMapping("/chat")
    public ChatResponseDTO askQuestion(@RequestBody @Valid ChatRequestDTO chatDto) {
    	return service.chat(chatDto.conversationId(), chatDto.message());
    }
}

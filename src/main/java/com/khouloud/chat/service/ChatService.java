package com.khouloud.chat.service;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import com.khouloud.chat.dto.ChatResponseDTO;
import com.khouloud.chat.dto.ChatRole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 

@Service
public class ChatService {
    private static final Logger log = LoggerFactory.getLogger(ChatService.class);

	private final ChatClient chatClient;
	private final RedisService redis;
	private final ObjectMapper mapper  = new ObjectMapper();

	public ChatService(ChatClient chatClient, RedisService redis) {
	    this.chatClient = chatClient;
	    this.redis = redis;
 	}

    public ChatResponseDTO chat(
            String conversationId,
            String question) {

        String key = "chat:" + conversationId;

        List<String> raw = redis.history(key);
        List<Message> messages = new ArrayList<>();

        if (raw != null) {
        	int maxHistory = 20; // last 20 turns 
            int fromIndex = Math.max(0, raw.size() - maxHistory);
            List<String> limited = raw.subList(fromIndex, raw.size());
            
            for (String json : limited) {
                try {
                    ChatRole turn = mapper.readValue(json, ChatRole.class);
                    if ("user".equals(turn.role())) {
                        messages.add(new UserMessage(turn.content()));
                    } else if ("ai".equals(turn.role())) {
                        messages.add(new AssistantMessage(turn.content()));
                    }
                } catch (JsonProcessingException e) {
                   log.warn("Skipping unparsable chat turn: {}", json, e);
                }
            }
        }

        String answer =
            chatClient.prompt()
                .messages(messages)
                .user(question)
                .call()
                .content();

        redis.push(key, serialize(ChatRole.user(question)));

        redis.push(key,serialize(ChatRole.ai(answer)));
 
        return new ChatResponseDTO(answer);
    }
    
    private String serialize(ChatRole role) {
        try {
            return mapper.writeValueAsString(role);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to serialize chat turn", e);
        }
    }
}
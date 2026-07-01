package com.khouloud.chat.dto;

public record ChatRole(String role, String content) {
    public static ChatRole user(String content) {
        return new ChatRole("user", content);
    }
    public static ChatRole ai(String content) {
        return new ChatRole("ai", content);
    }
}
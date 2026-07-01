package com.khouloud.chat.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequestDTO(@NotBlank String message,@NotBlank String conversationId) {}

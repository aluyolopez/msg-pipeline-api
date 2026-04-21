package com.msgpipeline.api.adapter.in.rest.dto;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;

// DTO de salida: NUNCA exponer la entidad de dominio directamente.
// Permite controlar qué campos se devuelven al cliente.
@Data
@Builder
public class MessageResponse {
    private String messageId;
    private String content;
    private String type;
    private String status;
    private Instant createdAt;
    private Instant processedAt;
}

package com.msgpipeline.api.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import jakarta.validation.constraints.NotBlank;

// @ConfigurationProperties: mapea el prefijo "app" del application.yml a esta clase.
// Ventaja: tipado fuerte — si falta una propiedad obligatoria, la app falla al arrancar.
@Component
@ConfigurationProperties(prefix = "app")
@Data
public class AppConfig {

    // Clase interna para agrupar propiedades de AWS
    private Aws aws = new Aws();

    @Data
    public static class Aws {
        @NotBlank(message = "La región AWS es obligatoria")
        private String region;

        @NotBlank(message = "El nombre de tabla DynamoDB es obligatorio")
        private String dynamodbTable;

        @NotBlank(message = "La URL de la cola SQS es obligatoria")
        private String sqsQueueUrl;
    }
}

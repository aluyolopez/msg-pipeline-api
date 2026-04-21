package com.msgpipeline.api.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

// HealthIndicator: Spring Boot Actuator invoca el método health() periódicamente.
// Visible en /actuator/health con los detalles configurados en application.yml.
@Component("awsConnectivity")
@RequiredArgsConstructor
public class AwsHealthIndicator implements HealthIndicator {

    private final AppConfig appConfig;

    @Override
    public Health health() {
        // Verificar que las variables de entorno están configuradas
        if (appConfig.getAws().getDynamodbTable() == null) {
            return Health.down().withDetail("error", "DYNAMODB_TABLE_NAME no configurado").build();
        }
        // En sesiones posteriores: verificar conectividad real con AWS SDK
        return Health.up()
            .withDetail("region", appConfig.getAws().getRegion())
            .withDetail("dynamodb-table", appConfig.getAws().getDynamodbTable())
            .build();
    }
}
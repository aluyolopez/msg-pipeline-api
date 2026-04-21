package com.msgpipeline.api;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

// @SpringBootApplication: activa auto-configuración completa de Spring Boot.
@SpringBootApplication
public class MsgPipelineApiApplication {

    public static void main(String[] args) {
        // SpringApplicationBuilder: fuerza el tipo SERVLET explícitamente.
        // Necesario para compatibilidad con aws-serverless-java-container 2.0.3
        // y Spring Boot 3.5 — el YAML solo no es suficiente en este caso.
        new SpringApplicationBuilder(MsgPipelineApiApplication.class)
            .web(WebApplicationType.SERVLET)
            .run(args);
    }
}
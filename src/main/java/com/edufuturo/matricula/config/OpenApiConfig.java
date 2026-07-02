package com.edufuturo.matricula.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Matrícula Cloud 360 - API")
                        .version("1.0.0")
                        .description("Especificación de servicios backend para la plataforma Matrícula Cloud 360 de EduFuturo. " +
                                "Permite gestionar la matrícula de estudiantes, programar la carga horaria y visualizar el dashboard de comisiones.")
                        .contact(new Contact()
                                .name("Soporte EduFuturo")
                                .email("soporte@edufuturo.edu.pe")));
    }
}

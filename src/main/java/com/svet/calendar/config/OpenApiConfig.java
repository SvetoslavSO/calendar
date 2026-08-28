package com.svet.calendar.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI calendarOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Грегорианский календарь API")
                        .version("1.1")
                        .description(
                                "REST API для Грегорианского календаря."
                                        + "Приложение строит григорианский календарь для любого года начиная с 1601."
                                        + "Интерфейс Thymeleaf доступен по пути /, Интерфейс Swagger доступен по пути /swagger-ui.html"
                        ));
    }
}

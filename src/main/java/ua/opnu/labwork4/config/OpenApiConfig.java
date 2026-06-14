package ua.opnu.labwork4.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI onlineCoursesOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Backend-сервіс управління системою онлайн-курсів")
                        .version("1.0.0")
                        .description("""
                                REST API для управління платформою онлайн-курсів.
                                Система дозволяє керувати студентами, викладачами,
                                курсами, категоріями та реєстраціями на курси.
                                Backend реалізовано за допомогою Spring Boot,
                                Spring Data JPA, Hibernate, PostgreSQL та OpenAPI 3.
                                """)
                        .contact(new Contact()
                                .name("Кафедра інформаційних технологій")
                                .email("dencrams@gmail.com")));
    }
}
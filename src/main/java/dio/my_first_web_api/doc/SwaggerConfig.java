package dio.my_first_web_api.doc;

import java.util.Arrays;
import java.util.HashSet;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
//Vamos usar SpringDoc ao invés do SpringFox por compatibilidade
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenApi(){
        return new OpenAPI()
            .info(new Info()
                    .title("Title - Rest API")
                    .description("API exemplo de uso de Springboot REST API")
                    .version("1.0")
                    .termsOfService("Termo de uso: Open source")
                    .license(new License()
                            .name("Licença - Sua empresa")
                            .url("https://ww.seusite.com.br"))
                    .contact(new Contact()
                            .name("Gustavo V.S.")
                            .email("vo@sesusite.com.br")
                            .url("https://github.com/GustavoV138"))
        );
    }
}

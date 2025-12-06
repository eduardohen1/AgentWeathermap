package br.com.ehmf.AgentWeathermap.configuration;

import br.com.ehmf.AgentWeathermap.service.interfaces.AiWeatherServiceInterface;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AiServiceConfig {

    @Value("${langchain4j.open-ai.chat-model.api-key:}")
    private String apiKey;
    @Value("${langchain4j.open-ai.chat-model-name:gpt-5.1}")
    private String modelName;

    @Bean
    public AiWeatherServiceInterface aiWeatherServiceInterface() {
        // Retorne uma implementação da interface
        // Exemplo: return new OpenAiWeatherServiceImpl(apiKey, modelName);
        return new AiWeatherServiceInterface() {
            @Override
            public String getWeatherForecast(String cityName, int days) {
                return "";
            }

            @Override
            public String getCityExists(String cityName) {
                return "";
            }
        };
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }



}

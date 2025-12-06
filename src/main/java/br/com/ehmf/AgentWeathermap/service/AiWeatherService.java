package br.com.ehmf.AgentWeathermap.service;

import br.com.ehmf.AgentWeathermap.exceptions.CityNotFoundException;
import br.com.ehmf.AgentWeathermap.model.WeatherForecastResponse;
import br.com.ehmf.AgentWeathermap.service.interfaces.AiWeatherServiceInterface;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AiWeatherService {

    private final ChatLanguageModel chatModel;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final AiWeatherServiceInterface aiWeatherServiceInterface;

    public AiWeatherService(
            AiWeatherServiceInterface aiWeatherServiceInterface,
            @Value("${langchain4j.open-ai.chat-model.api-key:}") String apiKey,
            @Value("${langchain4j.open-ai.chat-model-name:gpt-5.1}") String modelName

    ){
        this.chatModel = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .temperature(0.3)
                .build();
        this.aiWeatherServiceInterface = AiServices.builder(AiWeatherServiceInterface.class)
                .chatLanguageModel(chatModel)
                .build();
    }

    public WeatherForecastResponse getForecast(String city, int days) {
        try {
            if(!cityExists(city)) {
                throw new CityNotFoundException("City not found: " + city);
            }
            String aiResponse = aiWeatherServiceInterface.getWeatherForecast(city, days);
            return objectMapper.readValue(aiResponse, WeatherForecastResponse.class);
        } catch (CityNotFoundException e) {
            throw e;
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to parse weather forecast response", e);
        }
    }

    private boolean cityExists(String city) {
        String response = aiWeatherServiceInterface.getCityExists(city);
        return "YES".equalsIgnoreCase(response.trim());
    }

}

package br.com.ehmf.AgentWeathermap.controller;

import br.com.ehmf.AgentWeathermap.exceptions.CityNotFoundException;
import br.com.ehmf.AgentWeathermap.model.WeatherForecastResponse;
import br.com.ehmf.AgentWeathermap.service.AiWeatherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
@Tag(name = "Weather", description = "Endpoints para previsão do tempo")
public class WeatherController {

    private final AiWeatherService aiWeatherService;

    public WeatherController(AiWeatherService aiWeatherService) {
        this.aiWeatherService = aiWeatherService;
    }

    @GetMapping
    @Operation(summary = "Obter previsão do tempo", description = "Retorna a previsão do tempo para uma cidade específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Previsão obtida com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos")
    })
    public ResponseEntity<WeatherForecastResponse> getWeather(
            @Parameter(description = "Nome da cidade (ex: Passos, MG, BRASIL)", required = true)
            @RequestParam String city,
            @Parameter(description = "Número de dias de previsão")
            @RequestParam(defaultValue = "7") int days,
            @Parameter(description = "Chave de API", required = true, example = "AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6")
            @RequestParam String APPID) {

        WeatherForecastResponse forecast = aiWeatherService.getForecast(city, days);
        return ResponseEntity.ok(forecast);
    }

    @ExceptionHandler(CityNotFoundException.class)
    public ResponseEntity<String> handleCityNotFound(CityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}

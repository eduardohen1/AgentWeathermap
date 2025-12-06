package br.com.ehmf.AgentWeathermap.service.interfaces;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface AiWeatherServiceInterface {

    @SystemMessage(
            """
            Você é um agente especializado em clima.
            Busque os dados das previsões climáticas e forneça uma previsão detalhada.
            Para a cidade: "%s"
            Gere uma previsão para %d dias.
            Retorne APENAS um JSON VÁLIDO, no exato formato:
            {
              "city": "nome da cidade",
              "days": [
                {
                  "date": "YYYY-MM-DD",
                  "minTempC": 20.5,
                  "maxTempC": 28.9,
                  "description": "texto curto",
                  "humidity": 0.75,
                  "icon": "⛅"
                }
              ]
            }
            Não inclua texto fora do JSON.
            """
    )
    String getWeatherForecast(@UserMessage String cityName, @UserMessage int days);

    @SystemMessage(
            """
            Você é um agente especializado em clima.
            Verifique se a cidade fornecida existe.
            Responda apenas com "YES" se a cidade existir ou "NO" se não existir.
            Cidade fornecida: "%s"
            """
    )
    String getCityExists(@UserMessage String cityName);

}

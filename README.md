# AgentWeathermap

Projeto de agente de previsão de tempo desenvolvido como trabalho de desenvolvimento mobile, utilizando Spring Boot e LangChain4j para gerar previsões meteorológicas inteligentes.

## 📋 Descrição

O AgentWeathermap é uma API REST que fornece previsões do tempo para cidades utilizando inteligência artificial. O projeto integra o LangChain4j com OpenAI para gerar previsões meteorológicas detalhadas.

## 🚀 Tecnologias

- **Java 21**
- **Spring Boot 3.5.7**
- **LangChain4j 0.29.x** - Framework para desenvolvimento com LLMs
- **OpenAI** - Modelo de linguagem para geração de previsões
- **Spring Security** - Autenticação via API Key
- **SpringDoc OpenAPI 2.8.6** - Documentação automática da API
- **Jackson** - Processamento JSON
- **Maven** - Gerenciamento de dependências

## 📦 Instalação

### Pré-requisitos

- JDK 21
- Maven 3.6+
- Chave de API da OpenAI

### Passos

1. Clone o repositório:
```bash
git clone <url-do-repositorio>
cd AgentWeathermap
```

2. Configure as variáveis de ambiente no arquivo \`src/main/resources/application.properties\`:
```properties
langchain4j.open-ai.chat-model.api-key=\${OPENAI_API_KEY}
langchain4j.open-ai.chat-model.model-name=gpt-4o-mini
app.api-key=\${APP_API_KEY}
server.port=5000
```

3. Defina as variáveis de ambiente:
```bash
export OPENAI_API_KEY=sua-chave-openai
export APP_API_KEY=sua-chave-api
```

4. Compile e execute:
```bash
mvn clean install
mvn spring-boot:run
```

## 🔐 Autenticação

A API utiliza autenticação via API Key. Todas as requisições devem incluir o header:

```
X-API-Key: <sua-chave-api>
```

## 📚 Documentação da API

### Swagger UI

Acesse a documentação interativa em:

```
http://localhost:5000/swagger-ui.html
```

### OpenAPI JSON

Especificação OpenAPI disponível em:

```
http://localhost:5000/v3/api-docs
```

## 🔌 Endpoints

### GET /weather/forecast

Retorna a previsão do tempo para uma cidade específica.

**Parâmetros:**

- \`city\` (query, obrigatório) - Nome da cidade
- \`days\` (query, opcional, padrão: 5) - Número de dias de previsão (1-7)

**Headers:**

- \`X-API-Key\` (obrigatório) - Chave de autenticação

**Exemplo de requisição:**

```bash
curl -X GET "http://localhost:5000/weather/forecast?city=São Paulo&days=3" \\
  -H "X-API-Key: sua-chave-api"
```

**Exemplo de resposta (200 OK):**

```json
{
  "city": "São Paulo",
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
```

**Códigos de resposta:**

- \`200 OK\` - Previsão retornada com sucesso
- \`400 Bad Request\` - Parâmetros inválidos
- \`401 Unauthorized\` - API Key ausente ou inválida
- \`404 Not Found\` - Cidade não encontrada

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/br/com/ehmf/AgentWeathermap/
│   │   ├── AgentWeathermapApplication.java
│   │   ├── component/
│   │   │   └── ApiKeyFilter.java
│   │   ├── configuration/
│   │   │   ├── AiServiceConfig.java
│   │   │   ├── OpenApiConfig.java
│   │   │   └── SecurityConfig.java
│   │   ├── controller/
│   │   │   └── WeatherController.java
│   │   ├── exceptions/
│   │   │   ├── CityNotFoundException.java
│   │   │   └── GlobalExceptionHandler.java
│   │   ├── model/
│   │   │   ├── WeatherDay.java
│   │   │   └── WeatherForecastResponse.java
│   │   └── service/
│   │       ├── AiWeatherService.java
│   │       └── interfaces/
│   │           └── AiWeatherServiceInterface.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/br/com/ehmf/AgentWeathermap/
        └── AgentWeathermapApplicationTests.java
```

## 🔧 Configuração

### Propriedades da Aplicação

```properties
# Servidor
server.port=5000

# OpenAI
langchain4j.open-ai.chat-model.api-key=\${OPENAI_API_KEY}
langchain4j.open-ai.chat-model.model-name=gpt-4o-mini
langchain4j.open-ai.chat-model.temperature=0.7

# Segurança
app.api-key=\${APP_API_KEY}

# SpringDoc
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

## 📝 Versão

**Versão Atual:** 0.0.3

## 👨‍💻 Desenvolvimento

Para contribuir com o projeto:

1. Faça um fork do repositório
2. Crie uma branch para sua feature (\`git checkout -b feature/nova-feature\`)
3. Commit suas mudanças (\`git commit -am 'Adiciona nova feature'\`)
4. Push para a branch (\`git push origin feature/nova-feature\`)
5. Crie um Pull Request

## 📄 Licença

Este projeto é parte de um trabalho acadêmico de desenvolvimento mobile.

---

**Autor:** Me. Eduardo Henrique Marques Ferreira
**E-mail:** eduardohmferreira@gmail.com  
**Ano:** 2025
package br.com.ehmf.AgentWeathermap.model;

import java.util.List;

public class WeatherForecastResponse {

    private String city;
    private List<WeatherDay> days;

    public WeatherForecastResponse(){}
    public WeatherForecastResponse(String city, List<WeatherDay> days) {
        this.city = city;
        this.days = days;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<WeatherDay> getDays() {
        return days;
    }

    public void setDays(List<WeatherDay> days) {
        this.days = days;
    }
}

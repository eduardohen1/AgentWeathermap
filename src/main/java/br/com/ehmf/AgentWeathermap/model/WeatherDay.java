package br.com.ehmf.AgentWeathermap.model;

public class WeatherDay {

    private String date;
    private Double minTempC;
    private Double maxTempC;
    private String description;
    private Double humidity; // 0.0 a 1.0
    private String icon;     // ex: "☀️", "⛅", "🌧️"

    public WeatherDay(){}
    public WeatherDay(String date, Double minTempC, Double maxTempC, String description, Double humidity, String icon) {
        this.date = date;
        this.minTempC = minTempC;
        this.maxTempC = maxTempC;
        this.description = description;
        this.humidity = humidity;
        this.icon = icon;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Double getMinTempC() {
        return minTempC;
    }

    public void setMinTempC(Double minTempC) {
        this.minTempC = minTempC;
    }

    public Double getMaxTempC() {
        return maxTempC;
    }

    public void setMaxTempC(Double maxTempC) {
        this.maxTempC = maxTempC;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}

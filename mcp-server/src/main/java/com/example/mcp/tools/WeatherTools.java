package com.example.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class WeatherTools {

    @Tool(description = "Get the current weather for a given city")
    public String getCurrentWeather(
            @ToolParam(description = "The city name, e.g. 'London' or 'New York'") String city,
            @ToolParam(description = "Temperature unit: 'celsius' or 'fahrenheit'") String unit
    ) {
        // Replace with a real weather API call (e.g., OpenWeatherMap)
        return String.format("""
                Weather in %s:
                - Temperature: 22°%s
                - Condition: Partly Cloudy
                - Humidity: 65%%
                - Wind: 12 km/h
                """, city, unit.equalsIgnoreCase("celsius") ? "C" : "F");
    }

    @Tool(description = "Get a 3-day weather forecast for a given city")
    public String getWeatherForecast(
            @ToolParam(description = "The city name") String city
    ) {
        return String.format("""
                3-Day Forecast for %s:
                - Day 1: Sunny, 25°C
                - Day 2: Cloudy, 20°C
                - Day 3: Rainy, 17°C
                """, city);
    }
}
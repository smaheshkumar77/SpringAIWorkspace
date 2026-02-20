package com.example.mcp.config;

import com.example.mcp.tools.WeatherTools;
import com.example.mcp.tools.MathTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {

    /**
     * Register all tool classes here.
     * Spring AI MCP will automatically expose them via the MCP protocol.
     */
    /*
    @Bean
    public ToolCallbackProvider weatherTools(WeatherTools weatherTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(weatherTools)
                .build();
    }

    @Bean
    public ToolCallbackProvider mathTools(MathTools mathTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(mathTools)
                .build();
    }*/

       // ✅ Bean name is now "weatherToolsProvider" — no clash with @Service "weatherTools"
    @Bean
    public ToolCallbackProvider weatherToolsProvider(WeatherTools weatherTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(weatherTools)
                .build();
    }

    // ✅ Bean name is now "mathToolsProvider" — no clash with @Service "mathTools"
    @Bean
    public ToolCallbackProvider mathToolsProvider(MathTools mathTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(mathTools)
                .build();
    }

}
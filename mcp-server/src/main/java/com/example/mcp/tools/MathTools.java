package com.example.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class MathTools {

    @Tool(description = "Perform basic arithmetic: add, subtract, multiply, or divide two numbers")
    public double calculate(
            @ToolParam(description = "First number") double a,
            @ToolParam(description = "Second number") double b,
            @ToolParam(description = "Operator: '+', '-', '*', or '/'") String operator
    ) {
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) throw new ArithmeticException("Division by zero");
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Unknown operator: " + operator);
        };
    }
}
package com.bpm.springevents.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CalculatorService {

    public BigDecimal calculate(BigDecimal firstNumber, BigDecimal secondNumber, MathExpression mathExpression) {
        return mathExpression.calculateExpression(firstNumber, secondNumber);
    }
}

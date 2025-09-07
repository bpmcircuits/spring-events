package com.bpm.springevents.controller;

import com.bpm.springevents.domain.CalculatorDTO;
import com.bpm.springevents.events.event.CalculatorProcessEvent;
import com.bpm.springevents.service.CalculatorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Slf4j
@RestController
@RequestMapping("/v1/calculator")
public class CalculatorController implements ApplicationEventPublisherAware {

    private ApplicationEventPublisher publisher;

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @PostMapping("/add")
    public void add(@RequestBody CalculatorDTO calculatorDTO) {
        BigDecimal result = calculatorService.calculate(
                calculatorDTO.firstNumber(),
                calculatorDTO.secondNumber(),
                BigDecimal::add);
        publisher.publishEvent(new CalculatorProcessEvent(this, result, "addition"));
    }

    @PostMapping("/sub")
    public void sub(@RequestBody CalculatorDTO calculatorDTO) {
        BigDecimal result = calculatorService.calculate(
                calculatorDTO.firstNumber(),
                calculatorDTO.secondNumber(),
                BigDecimal::subtract);
        publisher.publishEvent(new CalculatorProcessEvent(this, result, "substraction"));
    }

    @PostMapping("/mult")
    public void mult(@RequestBody CalculatorDTO calculatorDTO) {
        BigDecimal result = calculatorService.calculate(
                calculatorDTO.firstNumber(),
                calculatorDTO.secondNumber(),
                BigDecimal::multiply);
        publisher.publishEvent(new CalculatorProcessEvent(this, result, "multiplication"));
    }

    @PostMapping("/div")
    public void div(@RequestBody CalculatorDTO calculatorDTO) {
        BigDecimal result = calculatorService.calculate(
                calculatorDTO.firstNumber(),
                calculatorDTO.secondNumber(),
                (a, b) -> {
                    if (b.compareTo(BigDecimal.ZERO) == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    return a.divide(b, 10, RoundingMode.HALF_UP);
                });
        publisher.publishEvent(new CalculatorProcessEvent(this, result, "division"));
    }


    @Override
    public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.publisher = applicationEventPublisher;
    }
}

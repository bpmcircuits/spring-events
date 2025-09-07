package com.bpm.springevents.events.event;

import org.springframework.context.ApplicationEvent;

import java.math.BigDecimal;

public class CalculatorProcessEvent extends ApplicationEvent {

    private String operation;
    private BigDecimal result;

    public CalculatorProcessEvent(Object source, BigDecimal result, String operation) {
        super(source);
        this.result = result;
        this.operation = operation;
    }

    public BigDecimal getResult() {
        return result;
    }

    public String getOperation() {
        return operation;
    }
}

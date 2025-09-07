package com.bpm.springevents.events.service;

import com.bpm.springevents.events.event.CalculatorProcessEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CalculatorProcessManager implements ApplicationListener<CalculatorProcessEvent> {
    @Override
    public void onApplicationEvent(CalculatorProcessEvent event) {
        System.out.println("Processing result of " + event.getOperation() + " operation: " + event.getResult());
    }
}

package com.bpm.springevents.controller;

import com.bpm.springevents.domain.ProductDTO;
import com.bpm.springevents.events.event.ProductRegisteredEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/products")
public class ProductController implements ApplicationEventPublisherAware {

    private ApplicationEventPublisher applicationEventPublisher;

    @PostMapping(path = "createProduct")
    public void createProduct(@RequestBody ProductDTO productDto) {
        System.out.println("Register product: " + productDto.productName());
        applicationEventPublisher.publishEvent(
                new ProductRegisteredEvent(
                        this,
                        productDto.productName(),
                        productDto.otherData()));
    }

    @Override
    public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }
}

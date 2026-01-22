package com.kafka_spring.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafka_spring.demo.producer.ProducerService;

@RestController
@RequestMapping
public class ClientController{

    private final ProducerService producerService;

    public ClientController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @GetMapping("/create-client")
    public String createClient(){
        producerService.sendCreatedClientEvent();
        return "Client creation event sent to Kafka!";
    }
}
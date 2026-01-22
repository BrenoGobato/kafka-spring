package com.kafka_spring.demo.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service //Class managed by Spring | @Service is a specialization of @Component | @Service is the business logic
public class ProducerService {

    //KafkaTemplate is the class that sends messages to Kafka, automatically configured by Spring Boot
    private final KafkaTemplate<String, String> kafkaTemplate;

    //That's a constructor injection. Spring will provide the KafkaTemplate instance
    public ProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    //Business method to send a "client created" event, assynchronously
    public void sendCreatedClientEvent(){
        kafkaTemplate.send(
        "clients-created", 
        "client-123" ,
        "New client created with success!"
        );
        //Here enters the logic when: a client is created | an API is called | a DB insert occurs

    }
}
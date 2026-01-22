package com.kafka_spring.demo.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service //Class managed by Spring | @Service is a specialization of @Component | @Service is the business logic
public class ConsumerService {

    @KafkaListener(
        topics="clients-created",
        groupId="group-accounting"
    )

    //Method wich receive message | Spring: makes the poll, deserialize and call the method
    public void consumir(String message){
        System.out.println("Message received: " + message);
        //Here enters the logic to: Save into a DB | Proccess events | Call another service
    }
}


/*Poll = asks Kafka: "is there a new message for me?";
When application runs:
1. Spring finds @KafkaList
2. Creates an internal container
3. This container runs own threads
4. It automatically calls poll, in loop
*/

/*Deserial
1. Kafka delivers byte[]
2. Spring calls Deserializer
3. Value becomes String
4. Spring realize that method expects String
5. It injects on parameter
 
If it were a DTO - it would deserialize JSON -> Convert to Object -> Inject on method
*/

/*Spring calls method
We never call this method -> consumerService.cosume(...)
Who call? The Spring's Kafka's container
1. Message comes
2. Container process
3. Spring finds the noted method
4. Invokes the method by reflection
5. Gives the parameter when ready
It's a callback
*/
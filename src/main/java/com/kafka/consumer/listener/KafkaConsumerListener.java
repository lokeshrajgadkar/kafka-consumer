package com.kafka.consumer.listener;

//import org.springframework.core.env.Environment;
import com.kafka.consumer.model.RiderLocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class KafkaConsumerListener {
    //private final static String TOPIC = "${spring.kafka.topic}";

//    @Autowired
//    private Environment environment;

    //String topic = Objects.requireNonNull(environment.getRequiredProperty(TOPIC));

    @KafkaListener(topics = "${spring.kafka.topic}", groupId = "my-group-id")
    public void listen(RiderLocation location){
        System.out.println("Rider location received: " + location.getRiderId() + " : " + location.getLatitude()
        + " : " + location.getLongitude());
    }

}

package com.endUser.endUser;

import org.apache.kafka.common.protocol.types.Field;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConfig {

    @KafkaListener(topics = AppConstant.LOCATION_TOPIC_NAME, groupId =  AppConstant.GROUP_ID)
    public void f(String value){
    System.out.println(value);
    }
}

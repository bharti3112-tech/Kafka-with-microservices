package com.deliveryBoy.deliveryBoy.Service;

import com.deliveryBoy.deliveryBoy.config.AppConstant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    public boolean updateLocation(String loc){

        this.kafkaTemplate.send(AppConstant.LOCATION_TOPIC_NAME,loc);
         return true;
    }
}

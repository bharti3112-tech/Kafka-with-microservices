package com.deliveryBoy.deliveryBoy.controller;

import com.deliveryBoy.deliveryBoy.Service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private KafkaService kafkaService;

    @PostMapping("/update")
    public ResponseEntity<?> updateLocation(){
        Map<String, String> locationMap = new HashMap<>();

        locationMap.put("location", UUID.randomUUID().toString());
        boolean success = this.kafkaService.updateLocation(locationMap.toString());
        if (success) {
            return ResponseEntity.ok("Location update sent to Kafka successfully!");
        } else {
            return ResponseEntity.status(500).body("Failed to send location update.");
        }
    }
}

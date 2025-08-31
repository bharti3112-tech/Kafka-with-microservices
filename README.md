# 🚚 Delivery Tracking System with Kafka

This project demonstrates a simple **event-driven architecture** using **Apache Kafka** with two Spring Boot microservices.

---

## 📌 Overview
- **Delivery Boy (Producer)**  
  - Sends delivery location updates to Kafka.  
  - Publishes messages to the topic: `location-update-topic`.  

- **End User (Consumer)**  
  - Listens to `location-update-topic`.  
  - Receives location updates in **real-time**, simulating live delivery tracking.  

---

## 🔄 Architecture Flow
```mermaid
flowchart LR
    A[Delivery Boy Service - Producer] -->|Publishes location| B((Kafka Broker))
    B -->|Forwards location| C[End User Service - Consumer]

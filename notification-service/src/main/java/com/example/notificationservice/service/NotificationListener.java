
package com.example.notificationservice.service;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationListener {
  @KafkaListener(topics="payment-completed")
  public void notifyUser(String orderId){
    System.out.println("Notification sent for order " + orderId);
  }
}

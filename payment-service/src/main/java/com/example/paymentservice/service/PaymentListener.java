
package com.example.paymentservice.service;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentListener {
  private final KafkaTemplate<String,String> kafka;
  public PaymentListener(KafkaTemplate<String,String> k){this.kafka=k;}

  @KafkaListener(topics="order-created")
  public void process(String orderId){
    kafka.send("payment-completed", orderId);
  }
}

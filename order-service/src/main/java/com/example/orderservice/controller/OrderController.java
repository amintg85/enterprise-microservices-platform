
package com.example.orderservice.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.kafka.core.KafkaTemplate;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;

@RestController
@RequestMapping("/orders")
public class OrderController {
  private final OrderRepository repo;
  private final KafkaTemplate<String,String> kafka;
  public OrderController(OrderRepository r, KafkaTemplate<String,String> k){this.repo=r;this.kafka=k;}

  @PostMapping
  public Order create(){
    Order o=new Order();
    o.setStatus("CREATED");
    repo.save(o);
    kafka.send("order-created", o.getId().toString());
    return o;
  }
}

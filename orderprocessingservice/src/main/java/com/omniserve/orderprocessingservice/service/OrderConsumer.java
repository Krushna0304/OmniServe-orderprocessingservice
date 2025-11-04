package com.omniserve.orderprocessingservice.service;

import com.omniserve.commondblib.event.OrderRequestEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {
    public final String TOPIC = "order_request";
    public final String GroupId = "supplier-group";

    @KafkaListener(topics=TOPIC,groupId = GroupId)
    public void ConsumeOrder(OrderRequestEvent orderRequestEvent)
    {
        //user web socket and display it  to the Web UI
        System.out.println("Order Received : " + orderRequestEvent.getOrderId() );
    }
}

package com.omniserve.orderprocessingservice.service;

import com.omniserve.commondblib.entity.Item;
import com.omniserve.commondblib.event.OrderRequestEvent;
import com.omniserve.commondblib.repository.ItemRepository;
import com.omniserve.commondblib.util.EventLogPrinter;
import com.omniserve.commondblib.util.Mapper;
import com.omniserve.orderprocessingservice.exeption.ItemNotFound;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {
    public final String TOPIC = "order_request";
    public final String GroupId = "supplier-group";

    @Autowired
    private ItemRepository itemRepository;

    @KafkaListener(topics=TOPIC,groupId = GroupId)
    public void ConsumeOrder( @Valid OrderRequestEvent orderRequestEvent)
    {
        //System.out.println("Order Received : " + orderRequestEvent.getOrderId() );
        Item item =  itemRepository.findByItemId(orderRequestEvent.getItemId()).orElseThrow(
                ()-> new ItemNotFound(orderRequestEvent.getItemId())
        );
        EventLogPrinter.logOrder(orderRequestEvent);
        EventLogPrinter.logItem(Mapper.toDto(item));
    }
}

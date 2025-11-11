package com.omniserve.orderprocessingservice.service;


import com.omniserve.commondblib.entity.ShipmentRequest;
import com.omniserve.commondblib.event.ShipmentRequestEvent;
import com.omniserve.commondblib.repository.OrderRequestRepository;
import com.omniserve.commondblib.repository.ShipmentRequestRepository;
import com.omniserve.commondblib.repository.SupplyInfoRepository;
import com.omniserve.commondblib.state.OrderState;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ShipmentProducer {

    @Autowired
    private KafkaTemplate<String,ShipmentRequestEvent> kafkaTemplate;

    @Autowired
    private ShipmentRequestRepository shipmentRequestRepository;

    @Autowired
    private SupplyInfoRepository supplyInfoRepository;

    @Autowired
    private OrderRequestRepository orderRequestRepository;

    public final String TOPIC = "shipment_request";

    @Transactional
    public ShipmentRequestEvent sendShipmentRequest( @Valid ShipmentRequestEvent shipmentRequestEvent) throws Exception
    {
       if( orderRequestRepository.processOrder(shipmentRequestEvent.getOrderId(),OrderState.CONFIRMED.name(),OrderState.READY_TO_DELIVER.name()).isEmpty()  ||
            supplyInfoRepository.processOrder(shipmentRequestEvent.getOrderId(),OrderState.CONFIRMED.name(), OrderState.READY_TO_DELIVER.name(),LocalDateTime.now()).isEmpty())
       {
           throw new ResponseStatusException(HttpStatus.CONFLICT,"Items not Ready for the Shipment");
       }

        shipmentRequestEvent.setOrderState(OrderState.READY_TO_DELIVER);

        ShipmentRequest shipmentRequest = ShipmentRequest.builder()
                        .orderId(shipmentRequestEvent.getOrderId())
                        .pickupLongitude(shipmentRequestEvent.getPickupLongitude())
                        .pickupLatitude(shipmentRequestEvent.getPickupLatitude())
                        .dropLongitude(shipmentRequestEvent.getDropLongitude())
                        .dropLatitude(shipmentRequestEvent.getDropLatitude())
                        .orderState(shipmentRequestEvent.getOrderState())
                        .userId(shipmentRequestEvent.getUserId())
                        .build();

        shipmentRequestRepository.save(shipmentRequest);

        shipmentRequestEvent.setShipmentId(shipmentRequest.getShipmentId());
        shipmentRequestEvent.setTimestamp(LocalDateTime.now());
        kafkaTemplate.send(TOPIC,shipmentRequestEvent.getShipmentId(),shipmentRequestEvent);
        return shipmentRequestEvent;
    }
}

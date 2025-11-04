package com.omniserve.orderprocessingservice.service;

import com.omniserve.commondblib.dto.ItemDto;
import com.omniserve.commondblib.entity.Item;
import com.omniserve.commondblib.entity.OrderRequest;
import com.omniserve.commondblib.entity.SupplyInfo;
import com.omniserve.commondblib.event.OrderRequestEvent;
import com.omniserve.commondblib.repository.ItemRepository;
import com.omniserve.commondblib.repository.OrderRequestRepository;
import com.omniserve.commondblib.repository.SupplyInfoRepository;
import com.omniserve.commondblib.state.OrderState;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SupplierService {

    @Autowired
    private OrderRequestRepository orderRequestRepository;

    @Autowired
    private SupplyInfoRepository supplyInfoRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Transactional
    public Boolean acceptOrder(String orderId)
    {
        String supplierId = "supplier123";
       Optional<String> userId = orderRequestRepository.processOrder(orderId,OrderState.PENDING.toString(),OrderState.CONFIRMED.toString());
        if(userId.isPresent()) {
            SupplyInfo supplyInfo = SupplyInfo.builder()
            .orderId(orderId)
            .userId(userId.get())
            .supplierId(supplierId)
            .orderState(OrderState.CONFIRMED)
                    .checkInTime(LocalDateTime.now())
            .build();

            supplyInfoRepository.save(supplyInfo);
            return true;
        }
        return false;
    }

    //Done
    public List<OrderRequestEvent> getPendingOrders(int intervalMinutes)
    {
            List<OrderRequest> pendingOrders = orderRequestRepository.getOrdersByStateAndTime(OrderState.PENDING.toString(), LocalDateTime.now(),intervalMinutes);
        List<OrderRequestEvent> orderRequestEventList = pendingOrders.stream()
                .map(order -> {
                    OrderRequestEvent event = new OrderRequestEvent();
                    event.setOrderId(order.getOrderId());
                    event.setUserId(order.getUserId());
                    event.setItemId(order.getItemId());
                    event.setOrderQuantity(order.getOrderQuantity());
                    event.setOrderState(order.getOrderState());
                    event.setTimestamp(order.getTimestamp());
                    return event;
                })
                .collect(Collectors.toList());
        return orderRequestEventList;
    }

    //Done
    public ItemDto addProductToInventory(ItemDto itemDto) throws Exception
    {
        Item item = Item.builder()
                .itemName(itemDto.getItemName())
                .itemDescription(itemDto.getItemDescription())
                .itemPrice(itemDto.getItemPrice())
                .itemImgUrl(itemDto.getItemImgUrl())
                .build();

        itemRepository.save(item);
        itemDto.setItemId(item.getItemId());
        return itemDto;
    }

}

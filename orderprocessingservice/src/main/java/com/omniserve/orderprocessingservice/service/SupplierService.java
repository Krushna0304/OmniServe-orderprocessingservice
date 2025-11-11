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

import com.omniserve.commondblib.util.Mapper;
import com.omniserve.orderprocessingservice.exeption.OrderNotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;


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
    public void acceptOrder(String orderId) throws ResponseStatusException,Exception{
        String supplierId = "supplier123";
       Optional<String> userId = orderRequestRepository.processOrder(orderId,OrderState.PENDING.toString(),OrderState.CONFIRMED.toString());
        if(!userId.isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Order Not Active");
        }
            SupplyInfo supplyInfo = SupplyInfo.builder()
            .orderId(orderId)
            .userId(userId.get())
            .supplierId(supplierId)
            .orderState(OrderState.CONFIRMED)
                    .checkInTime(LocalDateTime.now())
            .build();

            supplyInfoRepository.save(supplyInfo);
    }

    //Done
    public List<OrderRequestEvent> getPendingOrders(int intervalMinutes){
            List<OrderRequest> pendingOrders = orderRequestRepository.getOrdersByStateAndTime(OrderState.PENDING.toString(), LocalDateTime.now(),intervalMinutes);
        List<OrderRequestEvent> orderRequestEventList = pendingOrders.stream()
                .map(Mapper::toDto)
                .collect(Collectors.toList());
        return orderRequestEventList;
    }

    //Done
    public ItemDto addProductToInventory(ItemDto itemDto) throws Exception {
          itemRepository.save(Mapper.toEntity(itemDto));
          itemDto.setItemId(itemDto.getItemId());
          return itemDto;
    }

}

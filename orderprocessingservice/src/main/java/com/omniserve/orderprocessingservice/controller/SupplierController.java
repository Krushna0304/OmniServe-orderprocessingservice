package com.omniserve.orderprocessingservice.controller;

import com.omniserve.commondblib.dto.ItemDto;
import com.omniserve.commondblib.entity.ShipmentRequest;
import com.omniserve.commondblib.event.OrderRequestEvent;
import com.omniserve.commondblib.event.ShipmentRequestEvent;
import com.omniserve.orderprocessingservice.service.ShipmentProducer;
import com.omniserve.orderprocessingservice.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/supplier")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @Autowired
    private ShipmentProducer shipmentProducer;

    //Done
    @GetMapping("/pendingOrders")
    public ResponseEntity<?> pendingOrderRequests(int intervalMinutes)
    {
        try{
            List<OrderRequestEvent> orderRequests = supplierService.getPendingOrders(intervalMinutes);
            return new ResponseEntity<>(orderRequests,HttpStatus.FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //Done
    @PutMapping("/acceptOrder")
    public ResponseEntity<?> acceptOrder(@RequestParam("orderId") String orderId)
    {
        try{
            supplierService.acceptOrder(orderId) ;
            return new ResponseEntity<>(HttpStatus.ACCEPTED);
        }
        catch(ResponseStatusException ex)
        {
            return new ResponseEntity<>(ex.getMessage(),ex.getStatusCode());
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/sendShipment")
    public ResponseEntity<?> sendShipmentRequest(@RequestBody ShipmentRequestEvent shipmentRequestEvent)
    {
        try{;
            return new ResponseEntity<>(shipmentProducer.sendShipmentRequest(shipmentRequestEvent),HttpStatus.CREATED);
        }
        catch(ResponseStatusException ex)
        {
            return new ResponseEntity<>(ex.getMessage(),ex.getStatusCode());
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //Done
    @PostMapping("/addItem")
    public ResponseEntity<?> addProductToInventory(@RequestBody ItemDto itemDto)
    {
        try{
            return new ResponseEntity<>(supplierService.addProductToInventory(itemDto),HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    //Done
    @GetMapping("/health-check")
    public String checkHealth(){
        return "OK";
    }
}

package com.ecom.payment_service.service;

import com.ecom.payment_service.dto.OrderStatusUpdateRequestDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OrderClient {

    private final RestTemplate restTemplate;

    public OrderClient(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }

    public void updateOrderStatus(String orderID, String status){
        String url="http://localhost:6001/orders/"+orderID+"/status?status="+status;
        OrderStatusUpdateRequestDTO request=new OrderStatusUpdateRequestDTO(orderID,status);
        restTemplate.patchForObject(url,request, String.class);
    }
}

//localhost:6001/orders/ord-52f99132/status?status=CONFIRMED

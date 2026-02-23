package com.tejait.order_service;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@AllArgsConstructor
@RestController
@RequestMapping("orders")
public class OrderController {

    OrderService service;
@PostMapping("placeOrder")
    public Orders saveOrderDetails(@RequestBody OrderRequest request){
        return service.saveOrder(request);



    }


}

package com.RuleEngine.drools;


import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MegaOfferController {
    @Autowired
    private KieSession kieSession;


    @PostMapping("/order")
    public ResponseEntity<Order> orderNow(@RequestBody Order order){

    kieSession.insert(order);
    kieSession.fireAllRules();

    order.setDiscountedPrice(order.getPrice() -  order.getPrice() * order.getDiscount() / 100);

    return new ResponseEntity<>(order, HttpStatus.OK);
    }

}

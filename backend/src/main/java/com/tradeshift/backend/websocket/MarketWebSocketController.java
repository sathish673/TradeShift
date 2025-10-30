package com.tradeshift.backend.websocket;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class MarketWebSocketController {

    @MessageMapping("/updatePrice")
    @SendTo("/topic/prices")
    public PriceUpdate sendPriceUpdate(PriceUpdate priceUpdate) {
        return new PriceUpdate(priceUpdate.getSymbol(), priceUpdate.getPrice());
    }
}

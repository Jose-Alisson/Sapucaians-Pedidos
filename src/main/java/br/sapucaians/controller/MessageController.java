package br.sapucaians.controller;

import br.sapucaians.services.OrderService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Controller;
import org.springframework.web.socket.messaging.SessionConnectedEvent;

import java.security.Principal;
import java.util.Map;

@Controller
public class MessageController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private OrderService orderService;

    @MessageMapping("/{salaId}")
    public void handleSala(@DestinationVariable String salaId, String mensagem) {
        // Você pode salvar a mensagem, validar, etc.
        messagingTemplate.convertAndSend("/topic/" + salaId, mensagem);
    }

    @MessageMapping("/send/getOrders")
    public void enviarOrders(@Payload JsonNode jsonNode, @Headers Map<String, Object> headers){
        messagingTemplate.convertAndSend("/topic/orders", orderService.getAllByDate(jsonNode.get("date").asText()));
    }
}

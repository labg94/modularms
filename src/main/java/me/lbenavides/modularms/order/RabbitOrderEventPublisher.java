package me.lbenavides.modularms.order;

import me.lbenavides.modularms.config.RabbitMQConfig;
import me.lbenavides.modularms.order.api.OrderEventPublisher;
import me.lbenavides.modularms.order.api.OrderPlacedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component
class RabbitOrderEventPublisher implements OrderEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    RabbitOrderEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publishOrderPlaced(OrderPlacedEvent event) {
        String routingKey = "new-order." + event.productId();
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, routingKey, event);
    }
}

package me.lbenavides.modularms.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "modularms.events";

    @Bean
    public TopicExchange modulithEventsExchange() {
        return new TopicExchange(EXCHANGE_NAME, true, false);
    }

    // Optional: Create a test queue to verify messages are being published
    @Bean
    public Queue orderTestQueue() {
        return new Queue("test.order.queue", false, false, true);
    }

    @Bean
    public Binding orderTestBinding(Queue orderTestQueue, TopicExchange modulithEventsExchange) {
        return BindingBuilder.bind(orderTestQueue)
                             .to(modulithEventsExchange)
                             .with("new-order.*");
    }
}
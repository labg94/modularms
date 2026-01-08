package me.lbenavides.modularms.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.json.JsonMapper;

@Configuration
@EnableRabbit
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "modularms.events";

    @Bean
    public TopicExchange modulithEventsExchange() {
        return new TopicExchange(EXCHANGE_NAME, true, false);
    }

    @Bean
    public Queue orderTestQueue() {
        return new Queue("test.order.queue", true, false, false);
    }

    @Bean
    public Binding orderTestBinding(Queue orderTestQueue, TopicExchange modulithEventsExchange) {
        return BindingBuilder.bind(orderTestQueue)
                             .to(modulithEventsExchange)
                             .with("new-order.*");
    }

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        JsonMapper jsonMapper = JsonMapper
                .builder().build();

        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter(jsonMapper);
        // This allows the converter to trust the __TypeId__ header
        converter.setAlwaysConvertToInferredType(true);
        return converter;
    }


}
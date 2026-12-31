package com.claim.common.mq;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MqTopology {

    public static final String EXCHANGE = "claim.events";
    public static final String QUEUE = "claim.events.queue";
    public static final String ROUTING_KEY = "claim.#";

    @Bean
    public TopicExchange claimEventsExchange() {
        return new TopicExchange(EXCHANGE, true, false);
    }

    @Bean
    public Queue claimEventsQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public Binding claimEventsBinding(Queue claimEventsQueue, TopicExchange claimEventsExchange) {
        return BindingBuilder.bind(claimEventsQueue).to(claimEventsExchange).with(ROUTING_KEY);
    }
}

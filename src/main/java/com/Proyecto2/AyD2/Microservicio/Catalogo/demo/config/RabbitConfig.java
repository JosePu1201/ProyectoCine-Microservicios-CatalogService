package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String USER_EXCHANGE = "user.exchange";
    public static final String USER_QUEUE = "user.create.queue";
    public static final String USER_ROUTING_KEY = "user.created";

    public static final String MOVIE_EXCHANGE = "movie.exchange";
    public static final String MOVIE_CREATED_ROUTING_KEY = "movie.created";
    public static final String MOVIE_UPDATED_ROUTING_KEY = "movie.updated";
    @Bean
    public Queue userQueue() {
        return new Queue(USER_QUEUE, true); // durable
    }

    @Bean
    public TopicExchange userExchange() {
        return new TopicExchange(USER_EXCHANGE);
    }

    @Bean
    public Binding userBinding(Queue userQueue, TopicExchange userExchange) {
        return BindingBuilder
                .bind(userQueue)
                .to(userExchange)
                .with(USER_ROUTING_KEY);
    }


    @Bean
    public TopicExchange movieExchange() {
        return new TopicExchange(MOVIE_EXCHANGE);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
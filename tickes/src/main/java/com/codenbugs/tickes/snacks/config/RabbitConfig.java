package com.codenbugs.tickes.snacks.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${rabbitmq.exchange:snack.exchange}")
    private String exchangeName;

    @Value("${rabbitmq.routing.created:snack.created}")
    private String routingCreated;

    @Value("${rabbitmq.routing.sale:snack.sale}")
    private String routingSale;

    @Value("${rabbitmq.exchange.snackSale:snackSale.exchange}")
    private String snackSaleExchangeName;

    @Value("${rabbitmq.routing.snackSale_created:snackSale.created}")
    private String routingSnackSaleCreated;

    @Value("${rabbitmq.queues.snackSale_created_notify:snackSale.created.notify}")
    private String snackSaleCreatedQueueName;

    @Value("${rabbitmq.exchange.revSnackSale:revSnackSale.exchange}")
    private String revSnackSaleExchangeName;

    @Value("${rabbitmq.routing.revSnackSale_created:revSnackSale.created}")
    private String routingRevSnackSaleCreated;

    @Value("${rabbitmq.queues.revSnackSale_created_notify:revSnackSale.created.notify}")
    private String revSnackSaleCreatedQueueName;

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchangeName, true, false);
    }

    @Bean
    public Queue createdQueue() {
        return new Queue("snack.created.queue", true);
    }

    @Bean
    public Queue saleQueue() {
        return new Queue("snack.sale.queue", true);
    }

    @Bean
    public Binding bindingCreated(Queue createdQueue, TopicExchange exchange) {
        return BindingBuilder.bind(createdQueue).to(exchange).with(routingCreated);
    }

    @Bean
    public Binding bindingSale(Queue saleQueue, TopicExchange exchange) {
        return BindingBuilder.bind(saleQueue).to(exchange).with(routingSale);
    }

    @Bean
    public TopicExchange snackSaleExchange() {
        return new TopicExchange(snackSaleExchangeName, true, false);
    }

    @Bean
    public Queue snackSaleCreatedQueue() {
        return new Queue(snackSaleCreatedQueueName, true);
    }

    @Bean
    public Binding bindingSnackSaleCreated(Queue snackSaleCreatedQueue, TopicExchange snackSaleExchange) {
        return BindingBuilder.bind(snackSaleCreatedQueue).to(snackSaleExchange).with(routingSnackSaleCreated);
    }

    @Bean
    public TopicExchange revSnackSaleExchange() {
        return new TopicExchange(revSnackSaleExchangeName, true, false);
    }

    @Bean
    public Queue revSnackSaleCreatedQueue() {
        return new Queue(revSnackSaleCreatedQueueName, true);
    }

    @Bean
    public Binding bindingRevSnackSaleCreated(Queue revSnackSaleCreatedQueue, TopicExchange revSnackSaleExchange) {
        return BindingBuilder.bind(revSnackSaleCreatedQueue).to(revSnackSaleExchange).with(routingRevSnackSaleCreated);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        ObjectMapper objectMapper = new ObjectMapper();

        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter(objectMapper);

        var typeMapper = new org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper();
        typeMapper.setTypePrecedence(org.springframework.amqp.support.converter.Jackson2JavaTypeMapper.TypePrecedence.INFERRED);

        converter.setJavaTypeMapper(typeMapper);

        return converter;
    }

}

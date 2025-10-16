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
//Funcion para comvertir los datos a ObjetMapper y puede ser leido por si nos da el error SecurityException
    @Bean
    public MessageConverter jsonMessageConverter() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.activateDefaultTyping(
                LaissezFaireSubTypeValidator.instance,
                ObjectMapper.DefaultTyping.NON_FINAL
        );
        // Creamos el convertidor y le pasamos el ObjectMapper configurado
        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter(objectMapper);

        return converter;
    }

}

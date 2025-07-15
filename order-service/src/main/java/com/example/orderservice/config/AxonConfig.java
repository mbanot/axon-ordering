package com.example.orderservice.config;

import com.example.common.commands.OrderCommands;
import com.example.common.events.OrderEvents;
import com.thoughtworks.xstream.XStream;
import org.axonframework.serialization.xml.XStreamSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AxonConfig {

    @Bean
    public XStream xStream() {
        XStream xStream = new XStream();

        // Allow outer class and all its nested classes
        xStream.allowTypesByWildcard(new String[] {
                "com.example.common.commands.OrderCommands*",
                "com.example.common.events.OrderEvents*",
                "com.example.orderservice.saga.OrderSaga"
        });

//        // Alternative: Register specific nested class
//        xStream.allowTypeHierarchy(OrderCommands.class);
//        xStream.allowTypes(new Class<?>[] {
//                OrderCommands.ReserveInventoryCommand.class,
//                OrderEvents.OrderFailedEvent.class,
//                OrderEvents.InventoryReservedEvent.class,
//        });


        return xStream;
    }

    @Primary
    @Bean
    public XStreamSerializer xStreamSerializer(XStream xStream) {
        return XStreamSerializer.builder()
                .xStream(xStream)
                .build();
    }
}
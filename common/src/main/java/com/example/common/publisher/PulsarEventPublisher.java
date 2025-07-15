package com.example.common.publisher;

import org.apache.pulsar.client.api.Producer;
import org.apache.pulsar.client.api.PulsarClient;
import org.apache.pulsar.client.api.PulsarClientException;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class PulsarEventPublisher {

    private final PulsarClient pulsarClient;
    private final Producer<byte[]> producer;

    public PulsarEventPublisher() throws PulsarClientException {
        this.pulsarClient = PulsarClient.builder()
                .serviceUrl("pulsar://localhost:6650")
                .build();
        this.producer = pulsarClient.newProducer()
                .topic("axon-events")
                .create();
    }

    public void publish(EventMessage<?> event) {
        try {
            byte[] data = serialize(event);
            producer.send(data);
        } catch (PulsarClientException e) {
            e.printStackTrace();
        }
    }

    private byte[] serialize(EventMessage<?> event) {
        // Serialize with Jackson, Kryo, etc.
        return event.getPayload().toString().getBytes(StandardCharsets.UTF_8);
    }
}

package com.test.mqtt.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.integration.mqtt.event.MqttConnectionFailedEvent;
import org.springframework.integration.mqtt.event.MqttProtocolErrorEvent;
import org.springframework.integration.mqtt.event.MqttSubscribedEvent;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MqttConnectionEvent {

    @EventListener
    public void handleMqttConnectionFailedEvent(MqttConnectionFailedEvent event) {
        log.info("MQTT connection failed or lost");
        assert event.getCause() != null;
        log.info("Failure message: {}", event.getCause().getMessage());
    }

    @EventListener
    public void handleMqttSubscribedEvent(MqttSubscribedEvent event) {
        log.info("MQTT client successfully connected to Broker and subscribed to topics.");
        log.info("Subscribed topics: {}", event.toString());
    }

    @EventListener
    public void handleMqttProtocolErrorEvent(MqttProtocolErrorEvent event) {
        log.warn("MQTT error");
        log.warn("Error message: {}", event.toString());
    }
}


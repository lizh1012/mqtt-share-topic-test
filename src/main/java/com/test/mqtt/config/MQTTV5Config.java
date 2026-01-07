package com.test.mqtt.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.mqtt.core.Mqttv5ClientManager;

import java.util.UUID;

@Slf4j
@Configuration
@EnableConfigurationProperties(MQTTV5Properties.class)
@RequiredArgsConstructor
public class MQTTV5Config {

    private final MQTTV5Properties mqttV5Properties;

    @Bean
    public MqttConnectionOptions mqttConnectionOptions() {
        MqttConnectionOptions options = new MqttConnectionOptions();

        options.setServerURIs(mqttV5Properties.getUrls());
        options.setCleanStart(true);
        options.setAutomaticReconnect(true);
        options.setUserName(mqttV5Properties.getUsername());
        options.setPassword(mqttV5Properties.getPassword().getBytes());

        return options;
    }

    @Bean
    public Mqttv5ClientManager clientEventManager(
            MqttConnectionOptions options
    ) {
        String short_uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
//        String clientId = "client-event-test-" + short_uuid;
        String clientId = "client-event-test";
        return new Mqttv5ClientManager(options, clientId);
    }
}

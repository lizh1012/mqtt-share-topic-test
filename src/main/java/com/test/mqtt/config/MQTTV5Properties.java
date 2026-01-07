package com.test.mqtt.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "mqtt")
public class MQTTV5Properties {
    String[] urls;
    String username;
    String password;
}


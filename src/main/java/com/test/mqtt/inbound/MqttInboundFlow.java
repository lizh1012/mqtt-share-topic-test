package com.test.mqtt.inbound;


import com.test.mqtt.dto.IotEventDto;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.dsl.Transformers;
import org.springframework.integration.handler.LoggingHandler;
import org.springframework.integration.mqtt.core.Mqttv5ClientManager;
import org.springframework.integration.mqtt.inbound.Mqttv5PahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.support.MqttHeaders;


@Slf4j
@Configuration
public class MqttInboundFlow {

    @Bean
    public IntegrationFlow MqttInboundEventFlow(
            Mqttv5ClientManager clientEventManager) {
        String[] topics = new String[]{"test/topic/event/init"};
        return creatMqttFlow(clientEventManager, topics, IotEventDto.class);
    }


    private <T> IntegrationFlow creatMqttFlow(
            Mqttv5ClientManager clientManager,
            String[] topics,
            Class<T> dtoClass
    ) {

        String[] sharedTopics = {"$share/group1/my/topic", "test/my/topic"};
//        String[] sharedTopics = {"$share/group1/my/topic"};
//        String[] sharedTopics = {"#"};

        Mqttv5PahoMessageDrivenChannelAdapter adapter = new Mqttv5PahoMessageDrivenChannelAdapter(clientManager, topics);

        adapter.setPayloadType(byte[].class);

        for (String topic : sharedTopics) {
            log.info("Adding shared topic: {}", topic);
            adapter.addTopic(topic, 1);
        }

        return IntegrationFlow.from(adapter)
                .log(LoggingHandler.Level.INFO, "mqtt.inbound.raw",
                        m -> "Received from topic: " + m.getHeaders().get(MqttHeaders.RECEIVED_TOPIC))
                .transform(Transformers.objectToString())
                .transform(Transformers.fromJson(dtoClass))
                .handle(message -> {
                    log.info("Successfully parsed message and reached processing stage: {}", message.getPayload());
                    log.info("Message Headers: {}", message.getHeaders());
                    log.info("Original topic: {}", message.getHeaders().get(MqttHeaders.RECEIVED_TOPIC));
                })
                .get();
    }
}

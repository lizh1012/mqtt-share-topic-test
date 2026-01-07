package com.test.mqtt.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.Instant;

@Data
public class IotEventDto {


    @JsonProperty("deviceId")
    private String deviceId;        // 设备唯一标识

    @JsonProperty("deviceName")
    private String deviceName;

    @JsonProperty("t")
    private Instant timestamp;      // 设备产生事件的时间

    private Instant receivedAt = Instant.now(); // 平台接收时间

    @JsonProperty("eventId")
    private String eventId;       // 事件类型：INFO, WARN, ERROR, TRACE

    @JsonProperty("eventName")
    private String eventName;       // 事件类型：INFO, WARN, ERROR, TRACE

    @JsonProperty("eventType")
    private String eventType;       // 事件类型：INFO, WARN, ERROR, TRACE

    @JsonProperty("eventCode")
    private String eventCode;       // 业务码：如 "door_opened", "firmware_updated"

    @JsonProperty("eventDetail")
    private String eventDetail;

}

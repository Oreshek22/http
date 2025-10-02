package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ServiceStatusResponse {
    private String health;
    @JsonProperty("queue_size")
    private int queueSize;
    private String uptime;

    public ServiceStatusResponse(String health, int queueSize, String uptime) {
        this.health = health;
        this.queueSize = queueSize;
        this.uptime = uptime;
    }

    public String getHealth() { return health; }
    public int getQueueSize() { return queueSize; }
    public String getUptime() { return uptime; }
}

package com.example.demo.controller;

import com.example.demo.dto.ServiceStatusResponse;
import com.example.demo.service.AppUptimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceController {
    private final AppUptimeService uptime;

    public ServiceController(AppUptimeService uptime) {
        this.uptime = uptime;
    }

    @GetMapping("/service/status")
    public ServiceStatusResponse status() {
        return new ServiceStatusResponse("ok", 0, uptime.uptime());
    }
}

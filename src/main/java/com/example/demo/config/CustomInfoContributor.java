package com.example.demo.config;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

@Component
public class CustomInfoContributor implements InfoContributor {

    @Override
    public void contribute(Info.Builder builder) {
        builder.withDetail("application", "User Management API");
        builder.withDetail("version", "1.0.0");
        builder.withDetail("owner", "Lakshmi");
        builder.withDetail("status", "Actuator Info is working");
    }
}

package com.mrsapien.godamsetu;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AppApplication {

    public static void main(String[] args) {
        // Run in UTC so the app never depends on the laptop's time zone.
        // Windows reports "Asia/Calcutta", an old name PostgreSQL rejects.
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        SpringApplication.run(AppApplication.class, args);
    }
}
package com.challenge.ms.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PropertiesExternos {
    @Value("${libros.service.url}")
    private String librosServiceUrl;

    public String getLibrosServiceUrl() {
        return librosServiceUrl;
    }
}
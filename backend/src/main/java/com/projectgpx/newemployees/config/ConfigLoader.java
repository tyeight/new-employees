package com.projectgpx.newemployees.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.io.IOException;

@Component
public class ConfigLoader {
    private final ObjectMapper mapper = new ObjectMapper();
    private DatabaseConfigProps databaseConfig;
    private ApplicationConfigProps applicationConfig;

    @PostConstruct
    public void load() throws IOException {
        ClassPathResource dbRes = new ClassPathResource("config/database.json");
        ClassPathResource appRes = new ClassPathResource("config/application.json");
        databaseConfig = mapper.readValue(dbRes.getInputStream(), DatabaseConfigProps.class);
        applicationConfig = appRes.exists()
                ? mapper.readValue(appRes.getInputStream(), ApplicationConfigProps.class)
                : new ApplicationConfigProps();
    }

    public DatabaseConfigProps getDatabaseConfig() {
        return databaseConfig;
    }

    public ApplicationConfigProps getApplicationConfig() {
        return applicationConfig;
    }
}
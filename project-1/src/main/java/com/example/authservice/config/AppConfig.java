package com.example.authservice.config;

import org.machanism.macha.core.adapters.commercetools.user.CTUserAdapter;
import org.machanism.macha.core.commons.configurator.PropertiesConfigurator;
import org.machanism.macha.core.interactors.user.Login;
import org.machanism.macha.core.interactors.user.UserLookup;
import org.machanism.macha.core.interactors.user.UserRegister;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

@Configuration
@EnableConfigurationProperties(CommercetoolsProperties.class)
public class AppConfig {

    @Bean
    public CTUserAdapter ctUserAdapter(CommercetoolsProperties properties) throws IOException {
        Properties props = new Properties();
        props.setProperty("clientId", value(properties.getClientId()));
        props.setProperty("clientSecret", value(properties.getClientSecret()));
        props.setProperty("projectKey", value(properties.getProjectKey()));
        props.setProperty("scopes", value(properties.getScopes()));
        props.setProperty("serviceRegion", value(properties.getServiceRegion()));

        Path tempFile = Files.createTempFile("ctp", ".properties");
        try (OutputStream outputStream = Files.newOutputStream(tempFile)) {
            props.store(outputStream, "generated");
        }

        PropertiesConfigurator configurator = new PropertiesConfigurator(tempFile.toString());
        CTUserAdapter adapter = new CTUserAdapter(configurator);
        adapter.setAutoVerifyEmail(properties.isAutoVerifyEmail());
        return adapter;
    }

    @Bean
    public Login login(CTUserAdapter adapter) {
        return new Login(adapter);
    }

    @Bean
    public UserRegister userRegister(CTUserAdapter adapter) {
        return new UserRegister(adapter);
    }

    @Bean
    public UserLookup userLookup(CTUserAdapter adapter) {
        return new UserLookup(adapter);
    }

    private String value(String input) {
        return input == null ? "" : input;
    }
}

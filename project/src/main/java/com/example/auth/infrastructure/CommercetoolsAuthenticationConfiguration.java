package com.example.auth.infrastructure;

import org.machanism.macha.core.adapters.commercetools.user.CTUserAdapter;
import org.machanism.macha.core.commons.configurator.PropertiesConfigurator;
import org.machanism.macha.core.interactors.user.Login;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommercetoolsAuthenticationConfiguration {

    @Bean
    public PropertiesConfigurator commercetoolsConfigurator() {
        return new PropertiesConfigurator("ctp.properties");
    }

    @Bean
    public CTUserAdapter ctUserAdapter(PropertiesConfigurator commercetoolsConfigurator) {
        return new CTUserAdapter(commercetoolsConfigurator);
    }

    @Bean
    public Login loginInteractor(CTUserAdapter ctUserAdapter) {
        return new Login(ctUserAdapter);
    }
}

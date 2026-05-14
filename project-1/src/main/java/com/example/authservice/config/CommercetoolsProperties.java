package com.example.authservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "ctp")
public class CommercetoolsProperties {

    private String clientId;
    private String clientSecret;
    private String projectKey;
    private String scopes;
    private String serviceRegion = "GCP_EUROPE_WEST1";
    private boolean autoVerifyEmail = false;

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public String getProjectKey() {
        return projectKey;
    }

    public void setProjectKey(String projectKey) {
        this.projectKey = projectKey;
    }

    public String getScopes() {
        return scopes;
    }

    public void setScopes(String scopes) {
        this.scopes = scopes;
    }

    public String getServiceRegion() {
        return serviceRegion;
    }

    public void setServiceRegion(String serviceRegion) {
        this.serviceRegion = serviceRegion;
    }

    public boolean isAutoVerifyEmail() {
        return autoVerifyEmail;
    }

    public void setAutoVerifyEmail(boolean autoVerifyEmail) {
        this.autoVerifyEmail = autoVerifyEmail;
    }
}

package org.keycloak.testframework.server;

public class DefaultKeycloakServerConfig implements KeycloakServerConfig {

    @Override
    public KeycloakServerConfigBuilder configure(KeycloakServerConfigBuilder config) {
        Objects.requireNonNull(config, "config cannot be null");
        return config;
    }

}

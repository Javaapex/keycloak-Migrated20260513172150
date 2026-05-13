package org.keycloak.testframework.realm;

public class DefaultClientConfig implements ClientConfig {

    @Override
    public ClientBuilder configure(ClientBuilder client) {
        Objects.requireNonNull(client, "client cannot be null");
        return client;
    }

}

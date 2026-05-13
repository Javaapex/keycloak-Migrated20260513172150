package org.keycloak.testframework.admin;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;

public class AdminClientBuilder {

    private final AdminClientFactory adminClientFactory;
    private final KeycloakBuilder delegate;
    private boolean close = false;

    public AdminClientBuilder(AdminClientFactory adminClientFactory, KeycloakBuilder delegate) {
        this.adminClientFactory = adminClientFactory;
        this.delegate = delegate;
    }

    public AdminClientBuilder realm(String realm) {
        Objects.requireNonNull(realm, "realm cannot be null");
        delegate.realm(realm);
        return this;
    }

    public AdminClientBuilder grantType(String grantType) {
        Objects.requireNonNull(grantType, "grantType cannot be null");
        delegate.grantType(grantType);
        return this;
    }

    public AdminClientBuilder username(String username) {
        Objects.requireNonNull(username, "username cannot be null");
        delegate.username(username);
        return this;
    }

    public AdminClientBuilder password(String password) {
        Objects.requireNonNull(password, "password cannot be null");
        delegate.password(password);
        return this;
    }

    public AdminClientBuilder clientId(String clientId) {
        Objects.requireNonNull(clientId, "clientId cannot be null");
        delegate.clientId(clientId);
        return this;
    }

    public AdminClientBuilder scope(String scope) {
        Objects.requireNonNull(scope, "scope cannot be null");
        delegate.scope(scope);
        return this;
    }

    public AdminClientBuilder clientSecret(String clientSecret) {
        Objects.requireNonNull(clientSecret, "clientSecret cannot be null");
        delegate.clientSecret(clientSecret);
        return this;
    }

    public AdminClientBuilder authorization(String accessToken) {
        Objects.requireNonNull(accessToken, "accessToken cannot be null");
        delegate.authorization(accessToken);
        return this;
    }

    public AdminClientBuilder autoClose() {
        this.close = true;
        return this;
    }

    public Keycloak build() {
        Keycloak keycloak = delegate.build();
        if (close) {
            adminClientFactory.addToClose(keycloak);
        }
        return keycloak;
    }
}

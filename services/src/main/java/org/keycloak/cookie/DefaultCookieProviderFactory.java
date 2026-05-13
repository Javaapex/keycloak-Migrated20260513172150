package org.keycloak.cookie;

import org.keycloak.Config;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;

public class DefaultCookieProviderFactory implements CookieProviderFactory {

    @Override
    public CookieProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return new DefaultCookieProvider(session);
    }

    @Override
    public void init(Config.Scope config) {
        Objects.requireNonNull(config, "config cannot be null");
    }

    @Override
    public void postInit(KeycloakSessionFactory factory) {
        Objects.requireNonNull(factory, "factory cannot be null");
    }

    @Override
    public void close() {
    }

    @Override
    public String getId() {
        return "default";
    }

}

package org.keycloak.scim.model.resourcetype;

import org.keycloak.Config.Scope;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.scim.resource.spi.ScimResourceTypeProviderFactory;

public class ResourceTypeProviderFactory implements ScimResourceTypeProviderFactory<ResourceTypeProvider> {

    @Override
    public ResourceTypeProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return new ResourceTypeProvider(session);
    }

    @Override
    public void init(Scope config) {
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
        return "ResourceTypes";
    }
}

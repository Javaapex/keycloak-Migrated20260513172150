package org.keycloak.protocol.saml;

import org.keycloak.Config;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;

public class DefaultSamlArtifactResolverFactory implements ArtifactResolverFactory {
    
    /** SAML 2 artifact type code (0x0004). */
    public static final byte[] TYPE_CODE = {0, 4};

    private DefaultSamlArtifactResolver artifactResolver;

    @Override
    public DefaultSamlArtifactResolver create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return artifactResolver;
    }

    @Override
    public void init(Config.Scope config) {
        Objects.requireNonNull(config, "config cannot be null");
        // Nothing to initialize
    }

    @Override
    public void postInit(KeycloakSessionFactory factory) {
        Objects.requireNonNull(factory, "factory cannot be null");
        artifactResolver = new DefaultSamlArtifactResolver();
    }

    @Override
    public void close() {
        // Nothing to close
    }

    @Override
    public String getId() {
        return "default";
    }

}

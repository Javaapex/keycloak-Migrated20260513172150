package org.keycloak.testframework.oauth;

public class DefaultOAuthIdentityProviderConfig implements OAuthIdentityProviderConfig {
    @Override
    public OAuthIdentityProviderConfigBuilder configure(OAuthIdentityProviderConfigBuilder config) {
        Objects.requireNonNull(config, "config cannot be null");
        return config;
    }
}

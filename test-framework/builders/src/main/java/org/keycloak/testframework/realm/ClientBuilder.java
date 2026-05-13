package org.keycloak.testframework.realm;

import java.util.HashMap;
import java.util.Map;

import org.keycloak.representations.idm.ClientRepresentation;
import org.keycloak.representations.idm.ProtocolMapperRepresentation;

public class ClientBuilder extends Builder<ClientRepresentation> {

    private ClientBuilder(ClientRepresentation rep) {
        super(rep);
    }

    public static ClientBuilder create() {
        return new ClientBuilder(new ClientRepresentation()).enabled(true);
    }

    public static ClientBuilder create(String clientId) {
        return create().clientId(clientId);
    }

    public static ClientBuilder update(ClientRepresentation rep) {
        return new ClientBuilder(rep);
    }

    public ClientBuilder enabled(Boolean enabled) {
        Objects.requireNonNull(enabled, "enabled cannot be null");
        rep.setEnabled(enabled);
        return this;
    }

    public ClientBuilder clientId(String clientId) {
        Objects.requireNonNull(clientId, "clientId cannot be null");
        rep.setClientId(clientId);
        return this;
    }

    public ClientBuilder id(String id) {
        Objects.requireNonNull(id, "id cannot be null");
        rep.setId(id);
        return this;
    }

    public ClientBuilder secret(String secret) {
        Objects.requireNonNull(secret, "secret cannot be null");
        rep.setSecret(secret);
        return this;
    }

    public ClientBuilder name(String name) {
        Objects.requireNonNull(name, "name cannot be null");
        rep.setName(name);
        return this;
    }

    public ClientBuilder description(String description) {
        Objects.requireNonNull(description, "description cannot be null");
        rep.setDescription(description);
        return this;
    }

    public ClientBuilder type(String type) {
        Objects.requireNonNull(type, "type cannot be null");
        rep.setType(type);
        return this;
    }

    public ClientBuilder publicClient(Boolean publicClient) {
        Objects.requireNonNull(publicClient, "publicClient cannot be null");
        return publicClient(true);
    }

    public ClientBuilder publicClient(Boolean publicClient) {
        rep.setPublicClient(publicClient);
        return this;
    }

    public ClientBuilder redirectUris(String... redirectUris) {
        Objects.requireNonNull(redirectUris, "redirectUris cannot be null");
        rep.setRedirectUris(combine(rep.getRedirectUris(), redirectUris));
        return this;
    }

    public ClientBuilder adminUrl(String adminUrl) {
        Objects.requireNonNull(adminUrl, "adminUrl cannot be null");
        rep.setAdminUrl(adminUrl);
        return this;
    }

    public ClientBuilder rootUrl(String rootUrl) {
        Objects.requireNonNull(rootUrl, "rootUrl cannot be null");
        rep.setRootUrl(rootUrl);
        return this;
    }

    public ClientBuilder baseUrl(String baseUrl) {
        Objects.requireNonNull(baseUrl, "baseUrl cannot be null");
        rep.setBaseUrl(baseUrl);
        return this;
    }

    public ClientBuilder protocol(String protocol) {
        Objects.requireNonNull(protocol, "protocol cannot be null");
        rep.setProtocol(protocol);
        return this;
    }

    public ClientBuilder bearerOnly(Boolean bearerOnly) {
        Objects.requireNonNull(bearerOnly, "bearerOnly cannot be null");
        rep.setBearerOnly(bearerOnly);
        return this;
    }

    public ClientBuilder serviceAccountsEnabled() {
        return serviceAccountsEnabled(true);
    }

    public ClientBuilder serviceAccountsEnabled(Boolean enabled) {
        rep.setServiceAccountsEnabled(enabled);
        return this;
    }

    public ClientBuilder directAccessGrantsEnabled() {
        return directAccessGrantsEnabled(true);
    }

    public ClientBuilder directAccessGrantsEnabled(Boolean enabled) {
        rep.setDirectAccessGrantsEnabled(enabled);
        return this;
    }

    public ClientBuilder authorizationServicesEnabled(Boolean enabled) {
        serviceAccountsEnabled(enabled);
        rep.setAuthorizationServicesEnabled(enabled);
        return this;
    }

    public ClientBuilder fullScopeEnabled(Boolean enabled) {
        rep.setFullScopeAllowed(enabled);
        return this;
    }

    public ClientBuilder frontchannelLogout(Boolean enabled) {
        rep.setFrontchannelLogout(enabled);
        return this;
    }

    public ClientBuilder authenticatorType(String authenticatorType) {
        Objects.requireNonNull(authenticatorType, "authenticatorType cannot be null");
        rep.setClientAuthenticatorType(authenticatorType);
        return this;
    }

    public ClientBuilder attribute(String key, String value) {
        Objects.requireNonNull(value, "value cannot be null");
        Objects.requireNonNull(key, "key cannot be null");
        rep.setAttributes(Builder.createIfNull(rep.getAttributes(), HashMap::new));
        rep.getAttributes().put(key, value);
        return this;
    }

    public ClientBuilder attributes(Map<String, String> attributes) {
        Objects.requireNonNull(attributes, "attributes cannot be null");
        rep.setAttributes(combineMap(rep.getAttributes(), attributes));
        return this;
    }

    public ClientBuilder removeAttributes(String... keys) {
        Objects.requireNonNull(keys, "keys cannot be null");
        rep.setAttributes(removeKeys(rep.getAttributes(), keys));
        return this;
    }

    public ClientBuilder defaultClientScopes(String... defaultClientScopes) {
        Objects.requireNonNull(defaultClientScopes, "defaultClientScopes cannot be null");
        rep.setDefaultClientScopes(combine(rep.getDefaultClientScopes(), defaultClientScopes));
        return this;
    }

    public ClientBuilder optionalClientScopes(String... optionalClientScopes) {
        Objects.requireNonNull(optionalClientScopes, "optionalClientScopes cannot be null");
        rep.setOptionalClientScopes(combine(rep.getOptionalClientScopes(), optionalClientScopes));
        return this;
    }

    public ClientBuilder protocolMappers(ProtocolMapperRepresentation... mappers) {
        Objects.requireNonNull(mappers, "mappers cannot be null");
        rep.setProtocolMappers(combine(rep.getProtocolMappers(), mappers));
        return this;
    }

    @Deprecated
    public ClientBuilder defaultRoles(String... roles) {
        Objects.requireNonNull(roles, "roles cannot be null");
        rep.setDefaultRoles(combine(rep.getDefaultRoles(), roles));
        return this;
    }

    public ClientBuilder consentRequired(Boolean enabled) {
        rep.setConsentRequired(enabled);
        return this;
    }

    public ClientBuilder webOrigins(String... webOrigins) {
        Objects.requireNonNull(webOrigins, "webOrigins cannot be null");
        rep.setWebOrigins(combine(rep.getWebOrigins(), webOrigins));
        return this;
    }

    public ClientBuilder alwaysDisplayInConsole(Boolean alwaysDisplayInConsole) {
        Objects.requireNonNull(alwaysDisplayInConsole, "alwaysDisplayInConsole cannot be null");
        rep.setAlwaysDisplayInConsole(alwaysDisplayInConsole);
        return this;
    }

}

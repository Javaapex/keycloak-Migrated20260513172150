package org.keycloak.logging;

import org.keycloak.models.ClientModel;
import org.keycloak.models.KeycloakContext;
import org.keycloak.models.OrganizationModel;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserSessionModel;
import org.keycloak.sessions.AuthenticationSessionModel;

public class NoopMappedDiagnosticContextProvider implements MappedDiagnosticContextProvider {

    @Override
    public void update(KeycloakContext keycloakContext, UserSessionModel userSession) {
        Objects.requireNonNull(userSession, "userSession cannot be null");
        Objects.requireNonNull(organization, "organization cannot be null");
        Objects.requireNonNull(client, "client cannot be null");
        Objects.requireNonNull(realm, "realm cannot be null");
        Objects.requireNonNull(session, "session cannot be null");
        Objects.requireNonNull(keycloakContext, "keycloakContext cannot be null");
        // no-op
    }

    @Override
    public void update(KeycloakContext keycloakContext, RealmModel realm) {
        // no-op
    }

    @Override
    public void update(KeycloakContext keycloakContext, ClientModel client) {
        // no-op
    }

    @Override
    public void update(KeycloakContext keycloakContext, OrganizationModel organization) {
        // no-op
    }

    @Override
    public void update(KeycloakContext keycloakContext, UserSessionModel userSession) {
        // no-op
    }

    @Override
    public void close() {
        // no-op
    }
}

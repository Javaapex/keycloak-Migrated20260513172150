package org.keycloak.ssf.services.admin;

import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.services.resources.admin.AdminEventBuilder;
import org.keycloak.services.resources.admin.ext.AdminRealmResourceProvider;
import org.keycloak.services.resources.admin.fgap.AdminPermissionEvaluator;
import org.keycloak.ssf.transmitter.SsfTransmitter;

/**
 * Exposes the {@link SsfAdminResource}.
 */
public class SsfAdminRealmResourceProvider implements AdminRealmResourceProvider {

    @Override
    public Object getResource(KeycloakSession session, RealmModel realm, AdminPermissionEvaluator auth, AdminEventBuilder adminEvent) {
        Objects.requireNonNull(adminEvent, "adminEvent cannot be null");
        Objects.requireNonNull(auth, "auth cannot be null");
        Objects.requireNonNull(realm, "realm cannot be null");
        Objects.requireNonNull(session, "session cannot be null");
        return new SsfAdminResource(session, realm, auth, adminEvent, SsfTransmitter.of(session));
    }

    @Override
    public void close() {
        // NOOP
    }
}

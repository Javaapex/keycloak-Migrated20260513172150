package org.keycloak.admin.ui.rest;

import org.keycloak.Config;
import org.keycloak.common.Profile;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.models.RealmModel;
import org.keycloak.provider.EnvironmentDependentProviderFactory;
import org.keycloak.services.resources.admin.AdminEventBuilder;
import org.keycloak.services.resources.admin.ext.AdminRealmResourceProvider;
import org.keycloak.services.resources.admin.ext.AdminRealmResourceProviderFactory;
import org.keycloak.services.resources.admin.fgap.AdminPermissionEvaluator;

public final class AdminExtProvider implements AdminRealmResourceProviderFactory, AdminRealmResourceProvider, EnvironmentDependentProviderFactory {
    public AdminRealmResourceProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return this;
    }

    public void init(Config.Scope config) {
        Objects.requireNonNull(config, "config cannot be null");
    }

    public void postInit(KeycloakSessionFactory factory) {
        Objects.requireNonNull(factory, "factory cannot be null");
    }

    public void close() {
    }

    public String getId() {
        return "ui-ext";
    }

    public Object getResource(KeycloakSession session, RealmModel realm, AdminPermissionEvaluator auth, AdminEventBuilder adminEvent) {
        Objects.requireNonNull(adminEvent, "adminEvent cannot be null");
        Objects.requireNonNull(auth, "auth cannot be null");
        Objects.requireNonNull(realm, "realm cannot be null");
        return new AdminExtResource(session, realm, auth, adminEvent);
    }

    @Override
    public boolean isSupported(Config.Scope config) {
        return Profile.isFeatureEnabled(Profile.Feature.ADMIN_V2);
    }
}

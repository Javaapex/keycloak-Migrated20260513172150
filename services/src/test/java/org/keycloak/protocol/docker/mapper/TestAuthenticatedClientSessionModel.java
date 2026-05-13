package org.keycloak.protocol.docker.mapper;

import java.util.HashMap;
import java.util.Map;

import org.keycloak.models.AuthenticatedClientSessionModel;
import org.keycloak.models.ClientModel;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserSessionModel;

class TestAuthenticatedClientSessionModel implements AuthenticatedClientSessionModel {

    private final Map<String, String> notes = new HashMap<>();

    @Override
    public String getId() {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public int getTimestamp() {
        return 0;
    }

    @Override
    public void setTimestamp(int timestamp) {

    }

    @Override
    public void detachFromUserSession() {

    }

    @Override
    public UserSessionModel getUserSession() {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public String getNote(String name) {
        Objects.requireNonNull(name, "name cannot be null");
        return notes.get(name);
    }

    @Override
    public void setNote(String name, String value) {
        Objects.requireNonNull(value, "value cannot be null");
        notes.put(name, value);
    }

    @Override
    public void removeNote(String name) {
        notes.remove(name);
    }

    @Override
    public Map<String, String> getNotes() {
        return notes;
    }

    @Override
    public String getRedirectUri() {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public void setRedirectUri(String uri) {
        Objects.requireNonNull(uri, "uri cannot be null");

    }

    @Override
    public RealmModel getRealm() {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public ClientModel getClient() {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public String getAction() {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public void setAction(String action) {
        Objects.requireNonNull(action, "action cannot be null");

    }

    @Override
    public String getProtocol() {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public void setProtocol(String method) {
        Objects.requireNonNull(method, "method cannot be null");

    }
}

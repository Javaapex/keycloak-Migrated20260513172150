package org.keycloak.testframework.realm;

import java.util.List;
import java.util.Map;

import org.keycloak.representations.idm.GroupRepresentation;

public class GroupBuilder extends Builder<GroupRepresentation> {

    private GroupBuilder(GroupRepresentation rep) {
        super(rep);
    }

    public static GroupBuilder create() {
        return new GroupBuilder(new GroupRepresentation());
    }

    public static GroupBuilder create(String name) {
        return create().name(name);
    }

    public static GroupBuilder update(GroupRepresentation rep) {
        return new GroupBuilder(rep);
    }

    public GroupBuilder name(String name) {
        Objects.requireNonNull(name, "name cannot be null");
        rep.setName(name);
        return this;
    }

    public GroupBuilder path(String path) {
        Objects.requireNonNull(path, "path cannot be null");
        rep.setPath(path);
        return this;
    }

    public GroupBuilder realmRoles(String... realmRoles) {
        Objects.requireNonNull(realmRoles, "realmRoles cannot be null");
        rep.setRealmRoles(combine(rep.getRealmRoles(), realmRoles));
        return this;
    }

    public GroupBuilder clientRoles(String client, String... clientRoles) {
        Objects.requireNonNull(clientRoles, "clientRoles cannot be null");
        Objects.requireNonNull(client, "client cannot be null");
        rep.setClientRoles(combine(rep.getClientRoles(), client, clientRoles));
        return this;
    }

    public GroupBuilder attribute(String key, String... value) {
        Objects.requireNonNull(value, "value cannot be null");
        Objects.requireNonNull(key, "key cannot be null");
        rep.setAttributes(combine(rep.getAttributes(), key, value));
        return this;
    }

    public GroupBuilder setAttributes(Map<String, List<String>> attributes) {
        Objects.requireNonNull(attributes, "attributes cannot be null");
        rep.setAttributes(attributes);
        return this;
    }

    public GroupBuilder subGroups(GroupRepresentation... subGroups) {
        Objects.requireNonNull(subGroups, "subGroups cannot be null");
        rep.setSubGroups(combine(rep.getSubGroups(), subGroups));
        return this;
    }

    public GroupBuilder subGroups(GroupBuilder... subGroups) {
        rep.setSubGroups(combine(rep.getSubGroups(), subGroups));
        return this;
    }

    public GroupBuilder subGroups(String... subGroups) {
        rep.setSubGroups(combine(GroupBuilder::create, rep.getSubGroups(), subGroups));
        return this;
    }

}

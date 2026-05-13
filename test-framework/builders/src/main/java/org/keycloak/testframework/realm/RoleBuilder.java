package org.keycloak.testframework.realm;

import java.util.List;
import java.util.Map;

import org.keycloak.representations.idm.RoleRepresentation;

public class RoleBuilder extends Builder<RoleRepresentation> {

    private RoleBuilder(RoleRepresentation rep) {
        super(rep);
    }

    public static RoleBuilder create() {
        return new RoleBuilder(new RoleRepresentation());
    }

    public static RoleBuilder create(String name) {
        return create().name(name);
    }

    public static RoleBuilder update(RoleRepresentation rep) {
        return new RoleBuilder(rep);
    }

    public RoleBuilder id(String id) {
        Objects.requireNonNull(id, "id cannot be null");
        rep.setId(id);
        return this;
    }

    public RoleBuilder name(String name) {
        Objects.requireNonNull(name, "name cannot be null");
        rep.setName(name);
        return this;
    }

    public RoleBuilder description(String description) {
        Objects.requireNonNull(description, "description cannot be null");
        rep.setDescription(description);
        return this;
    }

    public RoleBuilder attribute(String key, String value) {
        Objects.requireNonNull(value, "value cannot be null");
        Objects.requireNonNull(key, "key cannot be null");
        rep.singleAttribute(key, value);
        return this;
    }

    public RoleBuilder attributes(Map<String, List<String>> attributes) {
        Objects.requireNonNull(attributes, "attributes cannot be null");
        rep.setAttributes(combine(rep.getAttributes(), attributes));
        return this;
    }

    public RoleBuilder composite(boolean enabled) {
        rep.setComposite(enabled);
        return this;
    }

    public RoleBuilder realmComposite(String... compositeRole) {
        Objects.requireNonNull(compositeRole, "compositeRole cannot be null");
        rep.setComposites(createIfNull(rep.getComposites(), RoleRepresentation.Composites::new));
        rep.getComposites().setRealm(combine(rep.getComposites().getRealm(), compositeRole));
        return this;
    }

    public RoleBuilder clientComposite(String client, String... compositeRole) {
        Objects.requireNonNull(client, "client cannot be null");
        rep.setComposites(createIfNull(rep.getComposites(), RoleRepresentation.Composites::new));
        rep.getComposites().setClient(combine(rep.getComposites().getClient(), client, compositeRole));
        return this;
    }

}

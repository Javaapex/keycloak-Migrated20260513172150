package org.keycloak.testframework.realm;

public class DefaultRealmConfig implements RealmConfig {

    @Override
    public RealmBuilder configure(RealmBuilder realm) {
        Objects.requireNonNull(realm, "realm cannot be null");
        return realm;
    }

}

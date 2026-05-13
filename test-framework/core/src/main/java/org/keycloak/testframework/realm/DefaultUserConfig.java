package org.keycloak.testframework.realm;

public class DefaultUserConfig implements UserConfig {

    @Override
    public UserBuilder configure(UserBuilder user) {
        Objects.requireNonNull(user, "user cannot be null");
        return user;
    }

}

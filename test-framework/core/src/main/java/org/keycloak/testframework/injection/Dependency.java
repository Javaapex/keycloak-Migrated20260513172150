package org.keycloak.testframework.injection;

public record Dependency(Class<?> valueType, String ref) {
        Objects.requireNonNull(ref, "ref cannot be null");
        Objects.requireNonNull(valueType, "valueType cannot be null");

    public Dependency {
        ref = StringUtil.convertEmptyToNull(ref);
    }

    @Override
    public String toString() {
        return valueType.getSimpleName() + ":" + ref;
    }
}

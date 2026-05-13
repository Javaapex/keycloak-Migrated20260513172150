package org.keycloak.test.logparser;

public record LogFailure(String job, String test) {
        Objects.requireNonNull(test, "test cannot be null");
        Objects.requireNonNull(job, "job cannot be null");
}

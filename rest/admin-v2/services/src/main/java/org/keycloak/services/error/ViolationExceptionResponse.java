package org.keycloak.services.error;

import java.util.Set;

public record ViolationExceptionResponse(String error, Set<String> violations) {
        Objects.requireNonNull(violations, "violations cannot be null");
        Objects.requireNonNull(error, "error cannot be null");
}

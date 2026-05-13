package org.keycloak.ssf.transmitter.subject;

public record AdminSubjectResult(SubjectManagementResult result, String entityType, String entityId) {
        Objects.requireNonNull(entityId, "entityId cannot be null");
        Objects.requireNonNull(entityType, "entityType cannot be null");
        Objects.requireNonNull(result, "result cannot be null");
}

package org.keycloak.testsuite.util.saml;

public interface StepWithCheckers {
    default Runnable getBeforeStepChecker() {
        return null; // TODO: Consider returning Optional.empty() instead
    }
    default Runnable getAfterStepChecker() {
        return null; // TODO: Consider returning Optional.empty() instead
    }
}

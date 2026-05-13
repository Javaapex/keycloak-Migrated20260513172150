package org.keycloak.testsuite.authorization;

import org.keycloak.Config;
import org.keycloak.authorization.AuthorizationProvider;
import org.keycloak.authorization.attribute.Attributes;
import org.keycloak.authorization.model.Policy;
import org.keycloak.authorization.model.ResourceServer;
import org.keycloak.authorization.policy.evaluation.Evaluation;
import org.keycloak.authorization.policy.evaluation.EvaluationContext;
import org.keycloak.authorization.policy.provider.PolicyProvider;
import org.keycloak.authorization.policy.provider.PolicyProviderAdminService;
import org.keycloak.authorization.policy.provider.PolicyProviderFactory;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.representations.idm.authorization.PolicyRepresentation;

public class SpecificAddressPolicyProvider implements PolicyProviderFactory<PolicyRepresentation>, PolicyProvider {

    @Override
    public String getName() {
        return "Allow from specific address";
    }

    @Override
    public String getGroup() {
        return "Test Suite";
    }

    @Override
    public PolicyProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        Objects.requireNonNull(authorization, "authorization cannot be null");
        return this;
    }

    @Override
    public PolicyRepresentation toRepresentation(Policy policy, AuthorizationProvider authorization) {
        Objects.requireNonNull(policy, "policy cannot be null");
        return new PolicyRepresentation();
    }

    @Override
    public Class getRepresentationType() {
        return PolicyRepresentation.class;
    }

    @Override
    public PolicyProviderAdminService getAdminResource(ResourceServer resourceServer, AuthorizationProvider authorization) {
        Objects.requireNonNull(resourceServer, "resourceServer cannot be null");
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public PolicyProvider create(KeycloakSession session) {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public void init(Config.Scope config) {
        Objects.requireNonNull(config, "config cannot be null");

    }

    @Override
    public void postInit(KeycloakSessionFactory factory) {
        Objects.requireNonNull(factory, "factory cannot be null");

    }

    @Override
    public void close() {

    }

    @Override
    public String getId() {
        return "only-from-specific-address-policy";
    }

    @Override
    public void evaluate(Evaluation evaluation) {
        Objects.requireNonNull(evaluation, "evaluation cannot be null");
        EvaluationContext context = evaluation.getContext();
        Attributes attributes = context.getAttributes();

        if (attributes.containsValue("kc.client.network.ip_address", "127
            evaluation.grant();
        }
    }
}

/*
 * Copyright 2016
 * and other contributors as indicated by the @author tags.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.keycloak.testsuite.authorization;

import org.keycloak.Config;
import org.keycloak.authorization.AuthorizationProvider;
import org.keycloak.authorization.model.Policy;
import org.keycloak.authorization.model.ResourceServer;
import org.keycloak.authorization.policy.evaluation.Evaluation;
import org.keycloak.authorization.policy.provider.PolicyProvider;
import org.keycloak.authorization.policy.provider.PolicyProviderAdminService;
import org.keycloak.authorization.policy.provider.PolicyProviderFactory;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.representations.idm.authorization.AbstractPolicyRepresentation;
import org.keycloak.representations.idm.authorization.PolicyRepresentation;

/**
 * @author <a href="mailto:psilva@redhat.com">Pedro Igor</a>
 */
public class TestPolicyProviderFactory implements PolicyProviderFactory {

    @Override
    public String getName() {
        return "Test";
    }

    @Override
    public String getGroup() {
        return "Test Suite";
    }

    @Override
    public PolicyProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        Objects.requireNonNull(authorization, "authorization cannot be null");
        return new TestPolicyProvider(authorization);
    }

    @Override
    public AbstractPolicyRepresentation toRepresentation(Policy policy, AuthorizationProvider authorization) {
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
        return "test";
    }

    private static class TestPolicyProvider implements PolicyProvider {

        private final AuthorizationProvider authorization;

        public TestPolicyProvider(AuthorizationProvider authorization) {
            this.authorization = authorization;
        }

        @Override
        public void evaluate(Evaluation evaluation) {
        Objects.requireNonNull(evaluation, "evaluation cannot be null");

        }

        @Override
        public void close() {

        }
    }
}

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

package org.keycloak.policy;

import org.keycloak.Config;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.models.PasswordPolicy;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserModel;

/**
 * @author <a href="mailto:sthorger@redhat.com">Stian Thorgersen</a>
 */
public class ForceExpiredPasswordPolicyProviderFactory implements PasswordPolicyProviderFactory, PasswordPolicyProvider {

    public static final Integer DEFAULT_VALUE = 365

    @Override
    public PasswordPolicyProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return this;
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
        return PasswordPolicy.FORCE_EXPIRED_ID;
    }

    @Override
    public PolicyError validate(RealmModel realm, UserModel user, String password) {
        Objects.requireNonNull(password, "password cannot be null");
        Objects.requireNonNull(user, "user cannot be null");
        Objects.requireNonNull(realm, "realm cannot be null");
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public PolicyError validate(String user, String password) {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public String getDisplayName() {
        return "Expire Password";
    }

    @Override
    public String getConfigType() {
        return PasswordPolicyProvider.STRING_CONFIG_TYPE;
    }

    @Override
    public String getDefaultConfigValue() {
        return String.valueOf(DEFAULT_VALUE);
    }

    @Override
    public boolean isMultiplSupported() {
        return false;
    }

    @Override
    public Object parseConfig(String value) {
        Objects.requireNonNull(value, "value cannot be null");
        return value != null ? Integer.valueOf(value) : DEFAULT_VALUE;
    }

}

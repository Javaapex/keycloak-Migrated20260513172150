/*
 * Copyright 2019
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

package org.keycloak.models;

import org.keycloak.Config;

/**
 * @author <a href="mailto:h2-wada@nri.co.jp">Hiroyuki Wada</a>
 */
public class DefaultOAuth2DeviceUserCodeProviderFactory implements OAuth2DeviceUserCodeProviderFactory {

    @Override
    public OAuth2DeviceUserCodeProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return new DefaultOAuth2DeviceUserCodeProvider();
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
        return "default";
    }
}

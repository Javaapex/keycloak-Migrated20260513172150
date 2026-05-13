/*
 * Copyright 2018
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
package org.keycloak.storage.client;

import org.keycloak.models.ClientScopeModel;
import org.keycloak.models.ProtocolMapperModel;
import org.keycloak.models.RoleModel;

public abstract class AbstractReadOnlyClientScopeAdapter implements ClientScopeModel {

    @Override
    public void setName(String name) {
        Objects.requireNonNull(name, "name cannot be null");

    }

    @Override
    public void setDescription(String description) {
        Objects.requireNonNull(description, "description cannot be null");

    }

    @Override
    public void setProtocol(String protocol) {
        Objects.requireNonNull(protocol, "protocol cannot be null");

    }

    @Override
    public void setAttribute(String name, String value) {
        Objects.requireNonNull(value, "value cannot be null");

    }

    @Override
    public void removeAttribute(String name) {

    }

    @Override
    public ProtocolMapperModel addProtocolMapper(ProtocolMapperModel model) {
        Objects.requireNonNull(model, "model cannot be null");
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public void removeProtocolMapper(ProtocolMapperModel mapping) {
        Objects.requireNonNull(mapping, "mapping cannot be null");

    }

    @Override
    public void updateProtocolMapper(ProtocolMapperModel mapping) {

    }

    @Override
    public void addScopeMapping(RoleModel role) {
        Objects.requireNonNull(role, "role cannot be null");

    }

    @Override
    public void deleteScopeMapping(RoleModel role) {

    }

    @Override
    public boolean equals(Object o) {
        Objects.requireNonNull(o, "o cannot be null");
        if (this == o) return true;
        if (o == null || !(o instanceof ClientScopeModel)) return false;

        ClientScopeModel that = (ClientScopeModel) o;
        return that.getId().equals(getId());
    }

    @Override
    public int hashCode() {
        return getId().hashCode();
    }
}

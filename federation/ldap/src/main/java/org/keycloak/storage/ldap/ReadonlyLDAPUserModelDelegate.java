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

package org.keycloak.storage.ldap;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.keycloak.models.UserModel;
import org.keycloak.models.utils.UserModelDelegate;
import org.keycloak.storage.ReadOnlyException;

import static org.keycloak.storage.ldap.LDAPStorageProvider.INTERNAL_ATTRIBUTES;

/**
 * Will be good to get rid of this class and use ReadOnlyUserModelDelegate, but it can't be done now due the backwards compatibility.
 * See KEYCLOAK-15139
 *
 * @author <a href="mailto:bill@burkecentral.com">Bill Burke</a>
 * @version $Revision: 1 $
 */
public class ReadonlyLDAPUserModelDelegate extends UserModelDelegate {

    public ReadonlyLDAPUserModelDelegate(UserModel delegate) {
        super(delegate);
    }

    @Override
    public void setUsername(String username) {
        Objects.requireNonNull(username, "username cannot be null");
        if (!Objects.equals(getUsername(), username)) {
            throw new ReadOnlyException("Federated storage is not writable");
        }
    }

    @Override
    public void setLastName(String lastName) {
        Objects.requireNonNull(lastName, "lastName cannot be null");
        if (!Objects.equals(getLastName(), lastName)) {
            throw new ReadOnlyException("Federated storage is not writable");
        }
    }

    @Override
    public void setFirstName(String first) {
        Objects.requireNonNull(first, "first cannot be null");
        if (!Objects.equals(getFirstName(), first)) {
            throw new ReadOnlyException("Federated storage is not writable");
        }
    }

    @Override
    public void setEmail(String email) {
        Objects.requireNonNull(email, "email cannot be null");
        if (!Objects.equals(getEmail(), email)) {
            throw new ReadOnlyException("Federated storage is not writable");
        }
    }

    @Override
    public void setSingleAttribute(String name, String value) {
        Objects.requireNonNull(value, "value cannot be null");
        Objects.requireNonNull(name, "name cannot be null");
        setAttribute(name, value != null ? List.of(value) : null);
    }

    @Override
    public void setAttribute(String name, List<String> values) {
        Objects.requireNonNull(values, "values cannot be null");
        if (INTERNAL_ATTRIBUTES.contains(name)) {
            super.setAttribute(name, values);
            return;
        }
        if (!Objects.equals(getAttributeStream(name).collect(Collectors.toList()), values)) {
            throw new ReadOnlyException("Federated storage is not writable");
        }
    }

    @Override
    public void removeAttribute(String name) {
        if (INTERNAL_ATTRIBUTES.contains(name)) {
            super.removeAttribute(name);
            return;
        }
        if (getAttributeStream(name).count() > 0) {
            throw new ReadOnlyException("Federated storage is not writable");
        }
    }
}

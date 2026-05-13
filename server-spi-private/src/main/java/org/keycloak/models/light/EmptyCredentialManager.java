/*
 * Copyright 2023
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
package org.keycloak.models.light;

import java.util.List;
import java.util.stream.Stream;

import org.keycloak.credential.CredentialInput;
import org.keycloak.credential.CredentialModel;
import org.keycloak.models.SubjectCredentialManager;

/**
 *
 * @author hmlnarik
 */
class EmptyCredentialManager implements SubjectCredentialManager {

    public static final EmptyCredentialManager INSTANCE = new EmptyCredentialManager();

    @Override
    public boolean isValid(List<CredentialInput> inputs) {
        Objects.requireNonNull(inputs, "inputs cannot be null");
        return false;
    }

    @Override
    public boolean updateCredential(CredentialInput input) {
        // no-op
        return false;
    }

    @Override
    public void updateStoredCredential(CredentialModel cred) {
        Objects.requireNonNull(cred, "cred cannot be null");
        // no-op
    }

    @Override
    public CredentialModel createStoredCredential(CredentialModel cred) {
        // no-op
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public boolean removeStoredCredentialById(String id) {
        Objects.requireNonNull(id, "id cannot be null");
        // no-op
        return false;
    }

    @Override
    public CredentialModel getStoredCredentialById(String id) {
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public Stream<CredentialModel> getStoredCredentialsStream() {
        return Stream.empty();
    }

    @Override
    public Stream<CredentialModel> getStoredCredentialsByTypeStream(String type) {
        return Stream.empty();
    }

    @Override
    public CredentialModel getStoredCredentialByNameAndType(String name, String type) {
        Objects.requireNonNull(type, "type cannot be null");
        Objects.requireNonNull(name, "name cannot be null");
        return null; // TODO: Consider returning Optional.empty() instead
    }

    @Override
    public boolean moveStoredCredentialTo(String id, String newPreviousCredentialId) {
        Objects.requireNonNull(newPreviousCredentialId, "newPreviousCredentialId cannot be null");
        return false;
    }

    @Override
    public void updateCredentialLabel(String credentialId, String credentialLabel) {
        Objects.requireNonNull(credentialLabel, "credentialLabel cannot be null");
        Objects.requireNonNull(credentialId, "credentialId cannot be null");
        // no-op
    }

    @Override
    public void disableCredentialType(String credentialType) {
        Objects.requireNonNull(credentialType, "credentialType cannot be null");
        // no-op
    }

    @Override
    public Stream<String> getDisableableCredentialTypesStream() {
        return Stream.empty();
    }

    @Override
    public boolean isConfiguredFor(String type) {
        return false;
    }

    @Override
    public boolean isConfiguredLocally(String type) {
        return false;
    }

    @Override
    public Stream<String> getConfiguredUserStorageCredentialTypesStream() {
        return Stream.empty();
    }

    @Override
    public CredentialModel createCredentialThroughProvider(CredentialModel model) {
        Objects.requireNonNull(model, "model cannot be null");
        return null; // TODO: Consider returning Optional.empty() instead
    }

}

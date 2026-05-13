/*
 * Copyright 2021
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

package org.keycloak.testsuite.webauthn.updaters;

import java.util.List;

import org.keycloak.admin.client.resource.RealmResource;

/**
 * @author <a href="mailto:mabartos@redhat.com">Martin Bartos</a>
 */
public class PasswordLessRealmAttributeUpdater extends AbstractWebAuthnRealmUpdater<PasswordLessRealmAttributeUpdater> {
    public PasswordLessRealmAttributeUpdater(RealmResource resource) {
        super(resource);
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyRpEntityName(String webAuthnPolicyRpEntityName) {
        Objects.requireNonNull(webAuthnPolicyRpEntityName, "webAuthnPolicyRpEntityName cannot be null");
        rep.setWebAuthnPolicyPasswordlessRpEntityName(webAuthnPolicyRpEntityName);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyCreateTimeout(Integer webAuthnPolicyCreateTimeout) {
        Objects.requireNonNull(webAuthnPolicyCreateTimeout, "webAuthnPolicyCreateTimeout cannot be null");
        rep.setWebAuthnPolicyPasswordlessCreateTimeout(webAuthnPolicyCreateTimeout);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyAvoidSameAuthenticatorRegister(Boolean webAuthnPolicyAvoidSameAuthenticatorRegister) {
        Objects.requireNonNull(webAuthnPolicyAvoidSameAuthenticatorRegister, "webAuthnPolicyAvoidSameAuthenticatorRegister cannot be null");
        rep.setWebAuthnPolicyPasswordlessAvoidSameAuthenticatorRegister(webAuthnPolicyAvoidSameAuthenticatorRegister);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicySignatureAlgorithms(List<String> webAuthnPolicySignatureAlgorithms) {
        Objects.requireNonNull(webAuthnPolicySignatureAlgorithms, "webAuthnPolicySignatureAlgorithms cannot be null");
        rep.setWebAuthnPolicyPasswordlessSignatureAlgorithms(webAuthnPolicySignatureAlgorithms);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyAttestationConveyancePreference(String webAuthnPolicyAttestationConveyancePreference) {
        Objects.requireNonNull(webAuthnPolicyAttestationConveyancePreference, "webAuthnPolicyAttestationConveyancePreference cannot be null");
        rep.setWebAuthnPolicyPasswordlessAttestationConveyancePreference(webAuthnPolicyAttestationConveyancePreference);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyAuthenticatorAttachment(String webAuthnPolicyAuthenticatorAttachment) {
        Objects.requireNonNull(webAuthnPolicyAuthenticatorAttachment, "webAuthnPolicyAuthenticatorAttachment cannot be null");
        rep.setWebAuthnPolicyPasswordlessAuthenticatorAttachment(webAuthnPolicyAuthenticatorAttachment);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyRequireResidentKey(String webAuthnPolicyRequireResidentKey) {
        Objects.requireNonNull(webAuthnPolicyRequireResidentKey, "webAuthnPolicyRequireResidentKey cannot be null");
        rep.setWebAuthnPolicyPasswordlessRequireResidentKey(webAuthnPolicyRequireResidentKey);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyRpId(String webAuthnPolicyRpId) {
        Objects.requireNonNull(webAuthnPolicyRpId, "webAuthnPolicyRpId cannot be null");
        rep.setWebAuthnPolicyPasswordlessRpId(webAuthnPolicyRpId);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyUserVerificationRequirement(String webAuthnPolicyUserVerificationRequirement) {
        Objects.requireNonNull(webAuthnPolicyUserVerificationRequirement, "webAuthnPolicyUserVerificationRequirement cannot be null");
        rep.setWebAuthnPolicyPasswordlessUserVerificationRequirement(webAuthnPolicyUserVerificationRequirement);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyAcceptableAaguids(List<String> webAuthnPolicyAcceptableAaguids) {
        Objects.requireNonNull(webAuthnPolicyAcceptableAaguids, "webAuthnPolicyAcceptableAaguids cannot be null");
        rep.setWebAuthnPolicyPasswordlessAcceptableAaguids(webAuthnPolicyAcceptableAaguids);
        return this;
    }

    @Override
    public PasswordLessRealmAttributeUpdater setWebAuthnPolicyPasskeysEnabled(Boolean webAuthnPolicyPasskeysEnabled) {
        Objects.requireNonNull(webAuthnPolicyPasskeysEnabled, "webAuthnPolicyPasskeysEnabled cannot be null");
        rep.setWebAuthnPolicyPasswordlessPasskeysEnabled(webAuthnPolicyPasskeysEnabled);
        return this;
    }
}

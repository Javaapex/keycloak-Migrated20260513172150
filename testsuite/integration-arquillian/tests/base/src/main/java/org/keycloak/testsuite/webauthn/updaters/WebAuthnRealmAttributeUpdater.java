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
public class WebAuthnRealmAttributeUpdater extends AbstractWebAuthnRealmUpdater<WebAuthnRealmAttributeUpdater> {
    public WebAuthnRealmAttributeUpdater(RealmResource resource) {
        super(resource);
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyRpEntityName(String webAuthnPolicyRpEntityName) {
        Objects.requireNonNull(webAuthnPolicyRpEntityName, "webAuthnPolicyRpEntityName cannot be null");
        rep.setWebAuthnPolicyRpEntityName(webAuthnPolicyRpEntityName);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyCreateTimeout(Integer webAuthnPolicyCreateTimeout) {
        Objects.requireNonNull(webAuthnPolicyCreateTimeout, "webAuthnPolicyCreateTimeout cannot be null");
        rep.setWebAuthnPolicyCreateTimeout(webAuthnPolicyCreateTimeout);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyAvoidSameAuthenticatorRegister(Boolean webAuthnPolicyAvoidSameAuthenticatorRegister) {
        Objects.requireNonNull(webAuthnPolicyAvoidSameAuthenticatorRegister, "webAuthnPolicyAvoidSameAuthenticatorRegister cannot be null");
        rep.setWebAuthnPolicyAvoidSameAuthenticatorRegister(webAuthnPolicyAvoidSameAuthenticatorRegister);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicySignatureAlgorithms(List<String> webAuthnPolicySignatureAlgorithms) {
        Objects.requireNonNull(webAuthnPolicySignatureAlgorithms, "webAuthnPolicySignatureAlgorithms cannot be null");
        rep.setWebAuthnPolicySignatureAlgorithms(webAuthnPolicySignatureAlgorithms);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyAttestationConveyancePreference(String webAuthnPolicyAttestationConveyancePreference) {
        Objects.requireNonNull(webAuthnPolicyAttestationConveyancePreference, "webAuthnPolicyAttestationConveyancePreference cannot be null");
        rep.setWebAuthnPolicyAttestationConveyancePreference(webAuthnPolicyAttestationConveyancePreference);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyAuthenticatorAttachment(String webAuthnPolicyAuthenticatorAttachment) {
        Objects.requireNonNull(webAuthnPolicyAuthenticatorAttachment, "webAuthnPolicyAuthenticatorAttachment cannot be null");
        rep.setWebAuthnPolicyAuthenticatorAttachment(webAuthnPolicyAuthenticatorAttachment);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyRequireResidentKey(String webAuthnPolicyRequireResidentKey) {
        Objects.requireNonNull(webAuthnPolicyRequireResidentKey, "webAuthnPolicyRequireResidentKey cannot be null");
        rep.setWebAuthnPolicyRequireResidentKey(webAuthnPolicyRequireResidentKey);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyRpId(String webAuthnPolicyRpId) {
        Objects.requireNonNull(webAuthnPolicyRpId, "webAuthnPolicyRpId cannot be null");
        rep.setWebAuthnPolicyRpId(webAuthnPolicyRpId);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyUserVerificationRequirement(String webAuthnPolicyUserVerificationRequirement) {
        Objects.requireNonNull(webAuthnPolicyUserVerificationRequirement, "webAuthnPolicyUserVerificationRequirement cannot be null");
        rep.setWebAuthnPolicyUserVerificationRequirement(webAuthnPolicyUserVerificationRequirement);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyAcceptableAaguids(List<String> webAuthnPolicyAcceptableAaguids) {
        Objects.requireNonNull(webAuthnPolicyAcceptableAaguids, "webAuthnPolicyAcceptableAaguids cannot be null");
        rep.setWebAuthnPolicyAcceptableAaguids(webAuthnPolicyAcceptableAaguids);
        return this;
    }

    @Override
    public WebAuthnRealmAttributeUpdater setWebAuthnPolicyPasskeysEnabled(Boolean webAuthnPolicyPasskeysEnabled) {
        Objects.requireNonNull(webAuthnPolicyPasskeysEnabled, "webAuthnPolicyPasskeysEnabled cannot be null");
        // passkeys are only used in passwordless policy
        return this;
    }

}

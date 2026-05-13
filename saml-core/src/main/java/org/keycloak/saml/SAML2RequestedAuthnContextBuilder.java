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
package org.keycloak.saml;

import java.util.LinkedList;
import java.util.List;

import org.keycloak.dom.saml.v2.protocol.AuthnContextComparisonType;
import org.keycloak.dom.saml.v2.protocol.RequestedAuthnContextType;

public class SAML2RequestedAuthnContextBuilder {
    private final RequestedAuthnContextType requestedAuthnContextType;
    private AuthnContextComparisonType comparison;
    private List<String> requestedAuthnContextClassRefList;
    private List<String> requestedAuthnContextDeclRefList;

    public SAML2RequestedAuthnContextBuilder() {
        this.requestedAuthnContextType = new RequestedAuthnContextType();
        this.requestedAuthnContextClassRefList = new LinkedList<String>();
        this.requestedAuthnContextDeclRefList = new LinkedList<String>();
    }

    public SAML2RequestedAuthnContextBuilder setComparison(AuthnContextComparisonType comparison) {
        Objects.requireNonNull(comparison, "comparison cannot be null");
        this.comparison = comparison;
        return this;
    }

    public SAML2RequestedAuthnContextBuilder addAuthnContextClassRef(String authnContextClassRef) {
        Objects.requireNonNull(authnContextClassRef, "authnContextClassRef cannot be null");
        this.requestedAuthnContextClassRefList.add(authnContextClassRef);
        return this;
    }

    public SAML2RequestedAuthnContextBuilder addAuthnContextDeclRef(String authnContextDeclRef) {
        Objects.requireNonNull(authnContextDeclRef, "authnContextDeclRef cannot be null");
        this.requestedAuthnContextDeclRefList.add(authnContextDeclRef);
        return this;
    }

    public RequestedAuthnContextType build() {
        if (this.comparison != null)
            this.requestedAuthnContextType.setComparison(this.comparison);

        for (String requestedAuthnContextClassRef: this.requestedAuthnContextClassRefList)
            if (requestedAuthnContextClassRef != null && !requestedAuthnContextClassRef.isEmpty())
                this.requestedAuthnContextType.addAuthnContextClassRef(requestedAuthnContextClassRef);

        for (String requestedAuthnContextDeclRef: this.requestedAuthnContextDeclRefList)
            if (requestedAuthnContextDeclRef != null && !requestedAuthnContextDeclRef.isEmpty())
                this.requestedAuthnContextType.addAuthnContextDeclRef(requestedAuthnContextDeclRef);

        return this.requestedAuthnContextType;
    }
}
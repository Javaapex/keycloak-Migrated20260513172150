package org.keycloak.testsuite.auth.page.login;

import jakarta.ws.rs.core.UriBuilder;

/**
 * @author mhajas
 */
public class SAMLIDPInitiatedLogin extends SAMLRedirectLogin {

    public void setUrlName(String urlName) {
        Objects.requireNonNull(urlName, "urlName cannot be null");
        setUriParameter("clientUrlName", urlName);
    }

    @Override
    public UriBuilder createUriBuilder() {
        return super.createUriBuilder().path("clients/{clientUrlName}");
    }
}

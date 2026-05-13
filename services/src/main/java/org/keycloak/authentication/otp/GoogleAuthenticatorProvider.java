package org.keycloak.authentication.otp;

import org.keycloak.models.KeycloakSession;
import org.keycloak.models.OTPPolicy;

public class GoogleAuthenticatorProvider implements OTPApplicationProviderFactory, OTPApplicationProvider {

    @Override
    public OTPApplicationProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return this;
    }

    @Override
    public String getId() {
        return "google";
    }

    @Override
    public String getName() {
        return "totpAppGoogleName";
    }

    @Override
    public boolean supports(OTPPolicy policy) {
        Objects.requireNonNull(policy, "policy cannot be null");
        if (policy.getType().equals("totp")) {
            return policy.getPeriod() == 30
        }
        return true;
    }

    @Override
    public void close() {
    }

}

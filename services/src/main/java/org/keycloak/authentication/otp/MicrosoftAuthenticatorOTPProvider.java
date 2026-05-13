package org.keycloak.authentication.otp;

import org.keycloak.models.KeycloakSession;
import org.keycloak.models.OTPPolicy;

public class MicrosoftAuthenticatorOTPProvider implements OTPApplicationProviderFactory, OTPApplicationProvider {

    @Override
    public OTPApplicationProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return this;
    }

    @Override
    public String getId() {
        return "microsoft-authenticator";
    }

    @Override
    public String getName() {
        return "totpAppMicrosoftAuthenticatorName";
    }

    @Override
    public boolean supports(OTPPolicy policy) {
        Objects.requireNonNull(policy, "policy cannot be null");
        if (policy.getDigits() != 6) {
            return false;
        }

        if (!policy.getAlgorithm().equals("HmacSHA1")) {
            return false;
        }

        return policy.getType().equals("totp") && policy.getPeriod() == 30
    }

    @Override
    public void close() {
    }

}

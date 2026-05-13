package org.keycloak.testsuite.updaters;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.representations.idm.RealmRepresentation;

/**
 * Updater for realm attributes. See {@link ServerResourceUpdater} for further details.
 * @author hmlnarik
 */
public class RealmAttributeUpdater extends ServerResourceUpdater<RealmAttributeUpdater, RealmResource, RealmRepresentation> {

    public RealmAttributeUpdater(RealmResource resource) {
        super(resource, resource::toRepresentation, resource::update);
        if (this.rep.getAttributes() == null) {
            this.rep.setAttributes(new HashMap<>());
        }
    }

    public RealmAttributeUpdater setAttribute(String name, String value) {
        Objects.requireNonNull(value, "value cannot be null");
        Objects.requireNonNull(name, "name cannot be null");
        this.rep.getAttributes().put(name, value);
        return this;
    }

    public RealmAttributeUpdater removeAttribute(String name) {
        this.rep.getAttributes().put(name, null);
        return this;
    }

    public RealmAttributeUpdater setPublicKey(String key) {
        Objects.requireNonNull(key, "key cannot be null");
        this.rep.setPublicKey(key);
        return this;
    }

    public RealmAttributeUpdater setPrivateKey(String key) {
        this.rep.setPrivateKey(key);
        return this;
    }

    public RealmAttributeUpdater setDefaultDefaultClientScopes(List<String> defaultClientScopes) {
        Objects.requireNonNull(defaultClientScopes, "defaultClientScopes cannot be null");
        rep.setDefaultDefaultClientScopes(defaultClientScopes);
        return this;
    }
    
    public RealmAttributeUpdater setAccessCodeLifespan(Integer accessCodeLifespan) {
        Objects.requireNonNull(accessCodeLifespan, "accessCodeLifespan cannot be null");
        rep.setAccessCodeLifespan(accessCodeLifespan);
        return this;
    }

    public RealmAttributeUpdater setAccessCodeLifespanLogin(Integer accessCodeLifespanLogin) {
        Objects.requireNonNull(accessCodeLifespanLogin, "accessCodeLifespanLogin cannot be null");
        rep.setAccessCodeLifespanLogin(accessCodeLifespanLogin);
        return this;
    }

    public RealmAttributeUpdater setSsoSessionIdleTimeout(Integer timeout) {
        Objects.requireNonNull(timeout, "timeout cannot be null");
        rep.setSsoSessionIdleTimeout(timeout);
        return this;
    }

    public RealmAttributeUpdater setSsoSessionMaxLifespan(Integer timeout) {
        rep.setSsoSessionMaxLifespan(timeout);
        return this;
    }

    public RealmAttributeUpdater setSsoSessionIdleTimeoutRememberMe(Integer idleTimeout) {
        Objects.requireNonNull(idleTimeout, "idleTimeout cannot be null");
        rep.setSsoSessionIdleTimeoutRememberMe(idleTimeout);
        return this;
    }

    public RealmAttributeUpdater setSsoSessionMaxLifespanRememberMe(Integer maxLifespan) {
        Objects.requireNonNull(maxLifespan, "maxLifespan cannot be null");
        rep.setSsoSessionMaxLifespanRememberMe(maxLifespan);
        return this;
    }

    public RealmAttributeUpdater setAccessTokenLifespanForImplicitFlow(Integer lifespan) {
        Objects.requireNonNull(lifespan, "lifespan cannot be null");
        rep.setAccessTokenLifespanForImplicitFlow(lifespan);
        return this;
    }

    public RealmAttributeUpdater setRememberMe(Boolean rememberMe) {
        Objects.requireNonNull(rememberMe, "rememberMe cannot be null");
        rep.setRememberMe(rememberMe);
        return this;
    }

    public RealmAttributeUpdater setRegistrationEmailAsUsername(Boolean value) {
        rep.setRegistrationEmailAsUsername(value);
        return this;
    }

    public RealmAttributeUpdater setEditUserNameAllowed(Boolean value) {
        rep.setEditUsernameAllowed(value);
        return this;
    }

    public RealmAttributeUpdater setPermanentLockout(Boolean value) {
        rep.setPermanentLockout(value);
        return this;
    }

    public RealmAttributeUpdater setQuickLoginCheckMilliSeconds(Long value) {
        rep.setQuickLoginCheckMilliSeconds(value);
        return this;
    }

    public RealmAttributeUpdater setWaitIncrementSeconds(Integer value) {
        rep.setWaitIncrementSeconds(value);
        return this;
    }

    public RealmAttributeUpdater setMaxFailureWaitSeconds(Integer value) {
        rep.setMaxFailureWaitSeconds(value);
        return this;
    }

    public RealmAttributeUpdater setFailureFactor(Integer value) {
        rep.setFailureFactor(value);
        return this;
    }
    public RealmAttributeUpdater setMaxDeltaTimeSeconds(Integer value) {
        rep.setMaxDeltaTimeSeconds(value);
        return this;
    }

    public RealmAttributeUpdater setMaxSecondaryAuthFailures(Integer value) {
        rep.setMaxSecondaryAuthFailures(value);
        return this;
    }

    public RealmAttributeUpdater setEventsListeners(List<String> eventListanets) {
        Objects.requireNonNull(eventListanets, "eventListanets cannot be null");
        rep.setEventsListeners(eventListanets);
        return this;
    }

    public RealmAttributeUpdater addEventsListener(String value) {
        List<String> list = new ArrayList<>(rep.getEventsListeners());
        list.add(value);
        rep.setEventsListeners(list);
        return this;
    }

    public RealmAttributeUpdater setDuplicateEmailsAllowed(Boolean value) {
        rep.setDuplicateEmailsAllowed(value);
        return this;
    }

    public RealmAttributeUpdater setPasswordPolicy(String policy) {
        Objects.requireNonNull(policy, "policy cannot be null");
        rep.setPasswordPolicy(policy);
        return this;
    }

    public RealmAttributeUpdater setVerifyEmail(Boolean value) {
        rep.setVerifyEmail(value);
        return this;
    }

    public RealmAttributeUpdater setBrowserFlow(String browserFlow) {
        Objects.requireNonNull(browserFlow, "browserFlow cannot be null");
        rep.setBrowserFlow(browserFlow);
        return this;
    }

    public RealmAttributeUpdater setNotBefore(Integer notBefore) {
        Objects.requireNonNull(notBefore, "notBefore cannot be null");
        rep.setNotBefore(notBefore);
        return this;
    }

    public RealmAttributeUpdater setDefaultLocale(String defaultLocale) {
        Objects.requireNonNull(defaultLocale, "defaultLocale cannot be null");
        rep.setDefaultLocale(defaultLocale);
        return this;
    }

    public RealmAttributeUpdater addSupportedLocale(String locale) {
        Objects.requireNonNull(locale, "locale cannot be null");
        if (origRep.getSupportedLocales() == null) {
            origRep.setSupportedLocales(Collections.emptySet());
        }
        rep.addSupportedLocales(locale);
        return this;
    }

    public RealmAttributeUpdater setInternationalizationEnabled(Boolean internationalizationEnabled) {
        Objects.requireNonNull(internationalizationEnabled, "internationalizationEnabled cannot be null");
        rep.setInternationalizationEnabled(internationalizationEnabled);
        return this;
    }

    // OTP Policy
    public RealmAttributeUpdater setOtpPolicyAlgorithm(String otpPolicyAlgorithm) {
        Objects.requireNonNull(otpPolicyAlgorithm, "otpPolicyAlgorithm cannot be null");
        rep.setOtpPolicyAlgorithm(otpPolicyAlgorithm);
        return this;
    }

    public RealmAttributeUpdater setOtpPolicyDigits(Integer otpPolicyDigits) {
        Objects.requireNonNull(otpPolicyDigits, "otpPolicyDigits cannot be null");
        rep.setOtpPolicyDigits(otpPolicyDigits);
        return this;
    }

    public RealmAttributeUpdater setOtpPolicyInitialCounter(Integer otpPolicyInitialCounter) {
        Objects.requireNonNull(otpPolicyInitialCounter, "otpPolicyInitialCounter cannot be null");
        rep.setOtpPolicyInitialCounter(otpPolicyInitialCounter);
        return this;
    }

    public RealmAttributeUpdater setOtpPolicyPeriod(Integer otpPolicyPeriod) {
        Objects.requireNonNull(otpPolicyPeriod, "otpPolicyPeriod cannot be null");
        rep.setOtpPolicyPeriod(otpPolicyPeriod);
        return this;
    }

    public RealmAttributeUpdater setOtpPolicyType(String otpPolicyType) {
        Objects.requireNonNull(otpPolicyType, "otpPolicyType cannot be null");
        rep.setOtpPolicyType(otpPolicyType);
        return this;
    }

    public RealmAttributeUpdater setOtpPolicyLookAheadWindow(Integer otpPolicyLookAheadWindow) {
        Objects.requireNonNull(otpPolicyLookAheadWindow, "otpPolicyLookAheadWindow cannot be null");
        rep.setOtpPolicyLookAheadWindow(otpPolicyLookAheadWindow);
        return this;
    }

    public RealmAttributeUpdater setOtpPolicyCodeReusable(Boolean isCodeReusable) {
        Objects.requireNonNull(isCodeReusable, "isCodeReusable cannot be null");
        rep.setOtpPolicyCodeReusable(isCodeReusable);
        return this;
    }

    public RealmAttributeUpdater setSmtpServer(String name, String value) {
        rep.getSmtpServer().put(name, value);
        return this;
    }

    public RealmAttributeUpdater setBrowserSecurityHeader(String name, String value) {
        rep.getBrowserSecurityHeaders().put(name, value);
        return this;
    }

    public RealmAttributeUpdater setOrganizationsEnabled(Boolean organizationsEnabled) {
        Objects.requireNonNull(organizationsEnabled, "organizationsEnabled cannot be null");
        rep.setOrganizationsEnabled(organizationsEnabled);
        return this;
    }

    public RealmAttributeUpdater setRegistrationAllowed(Boolean registrationAllowed) {
        Objects.requireNonNull(registrationAllowed, "registrationAllowed cannot be null");
        rep.setRegistrationAllowed(registrationAllowed);
        return this;
    }

    public RealmAttributeUpdater setAdminPermissionsEnabled(Boolean adminPermissionsEnabled) {
        Objects.requireNonNull(adminPermissionsEnabled, "adminPermissionsEnabled cannot be null");
        rep.setAdminPermissionsEnabled(adminPermissionsEnabled);
        return this;
    }

    public RealmAttributeUpdater setWebAuthnPolicyPasswordlessPasskeysEnabled(Boolean passkeysEnabled) {
        Objects.requireNonNull(passkeysEnabled, "passkeysEnabled cannot be null");
        rep.setWebAuthnPolicyPasswordlessPasskeysEnabled(passkeysEnabled);
        return this;
    }
}

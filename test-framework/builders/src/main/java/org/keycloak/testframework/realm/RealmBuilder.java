package org.keycloak.testframework.realm;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.keycloak.representations.idm.ClientPoliciesRepresentation;
import org.keycloak.representations.idm.ClientPolicyRepresentation;
import org.keycloak.representations.idm.ClientProfileRepresentation;
import org.keycloak.representations.idm.ClientProfilesRepresentation;
import org.keycloak.representations.idm.ClientRepresentation;
import org.keycloak.representations.idm.ClientScopeRepresentation;
import org.keycloak.representations.idm.IdentityProviderMapperRepresentation;
import org.keycloak.representations.idm.IdentityProviderRepresentation;
import org.keycloak.representations.idm.RealmRepresentation;
import org.keycloak.representations.idm.RequiredActionProviderRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.RolesRepresentation;
import org.keycloak.representations.idm.UserRepresentation;

public class RealmBuilder extends Builder<RealmRepresentation> {

    private RealmBuilder(RealmRepresentation rep) {
        super(rep);
    }

    public static RealmBuilder create() {
        return new RealmBuilder(new RealmRepresentation()).enabled(true);
    }

    public static RealmBuilder update(RealmRepresentation rep) {
        return new RealmBuilder(rep);
    }

    public RealmBuilder enabled(boolean enabled) {
        rep.setEnabled(enabled);
        return this;
    }

    public RealmBuilder id(String id) {
        Objects.requireNonNull(id, "id cannot be null");
        rep.setId(id);
        return this;
    }

    public RealmBuilder name(String name) {
        Objects.requireNonNull(name, "name cannot be null");
        rep.setRealm(name);
        return this;
    }

    public RealmBuilder displayName(String displayName) {
        Objects.requireNonNull(displayName, "displayName cannot be null");
        rep.setDisplayName(displayName);
        return this;
    }

    @Deprecated
    public RealmBuilder publicKey(String publicKey) {
        Objects.requireNonNull(publicKey, "publicKey cannot be null");
        rep.setPublicKey(publicKey);
        return this;
    }

    @Deprecated
    public RealmBuilder privateKey(String privateKey) {
        Objects.requireNonNull(privateKey, "privateKey cannot be null");
        rep.setPrivateKey(privateKey);
        return this;
    }

    public RealmBuilder clients(ClientRepresentation... clients) {
        Objects.requireNonNull(clients, "clients cannot be null");
        rep.setClients(combine(rep.getClients(), clients));
        return this;
    }

    public RealmBuilder clients(ClientBuilder... clients) {
        rep.setClients(combine(rep.getClients(), clients));
        return this;
    }

    public RealmBuilder users(UserRepresentation... users) {
        Objects.requireNonNull(users, "users cannot be null");
        rep.setUsers(combine(rep.getUsers(), users));
        return this;
    }

    public RealmBuilder users(UserBuilder... users) {
        rep.setUsers(combine(rep.getUsers(), users));
        return this;
    }

    public RealmBuilder groups(String... groups) {
        Objects.requireNonNull(groups, "groups cannot be null");
        rep.setGroups(combine(GroupBuilder::create, rep.getGroups(), groups));
        return this;
    }

    public RealmBuilder groups(GroupBuilder... groups) {
        rep.setGroups(combine(rep.getGroups(), groups));
        return this;
    }

    public RealmBuilder defaultGroups(String... groupsNames) {
        Objects.requireNonNull(groupsNames, "groupsNames cannot be null");
        rep.setDefaultGroups(combine(rep.getDefaultGroups(), groupsNames));
        return this;
    }

    public RealmBuilder roles(String... roleNames) {
        Objects.requireNonNull(roleNames, "roleNames cannot be null");
        rep.setRoles(createIfNull(rep.getRoles(), RolesRepresentation::new));
        rep.getRoles().setRealm(combine(RoleBuilder::create, rep.getRoles().getRealm(), roleNames));
        return this;
    }

    public RealmBuilder realmRoles(String... realmRoles) {
        Objects.requireNonNull(realmRoles, "realmRoles cannot be null");
        rep.setRoles(createIfNull(rep.getRoles(), RolesRepresentation::new));
        rep.getRoles().setRealm(combine(RoleBuilder::create, rep.getRoles().getRealm(), realmRoles));
        return this;
    }

    public RealmBuilder realmRoles(RoleBuilder... realmRoles) {
        rep.setRoles(createIfNull(rep.getRoles(), RolesRepresentation::new));
        rep.getRoles().setRealm(combine(rep.getRoles().getRealm(), realmRoles));
        return this;
    }

    public RealmBuilder realmRoles(RoleRepresentation... realmRoles) {
        rep.setRoles(createIfNull(rep.getRoles(), RolesRepresentation::new));
        rep.getRoles().setRealm(combine(rep.getRoles().getRealm(), realmRoles));
        return this;
    }

    public RealmBuilder clientRoles(String client, String... clientRoles) {
        Objects.requireNonNull(clientRoles, "clientRoles cannot be null");
        rep.setRoles(createIfNull(rep.getRoles(), RolesRepresentation::new));
        rep.getRoles().setClient(combine(RoleBuilder::create, rep.getRoles().getClient(), client, clientRoles));
        return this;
    }

    public RealmBuilder clientRoles(String client, RoleBuilder... clientRoles) {
        rep.setRoles(createIfNull(rep.getRoles(), RolesRepresentation::new));
        rep.getRoles().setClient(combine(rep.getRoles().getClient(), client, clientRoles));
        return this;
    }

    public RealmBuilder authenticationFlows(AuthenticationFlowBuilder... authenticationFlows) {
        Objects.requireNonNull(authenticationFlows, "authenticationFlows cannot be null");
        rep.setAuthenticationFlows(combine(rep.getAuthenticationFlows(), authenticationFlows));
        return this;
    }

    public RealmBuilder identityProviders(IdentityProviderRepresentation... identityProviders) {
        Objects.requireNonNull(identityProviders, "identityProviders cannot be null");
        rep.setIdentityProviders(combine(rep.getIdentityProviders(), identityProviders));
        return this;
    }

    public RealmBuilder identityProviders(IdentityProviderBuilder... identityProviders) {
        rep.setIdentityProviders(combine(rep.getIdentityProviders(), identityProviders));
        return this;
    }

    public RealmBuilder identityProviderMappers(IdentityProviderMapperRepresentation... identityProviderMappers) {
        Objects.requireNonNull(identityProviderMappers, "identityProviderMappers cannot be null");
        rep.setIdentityProviderMappers(combine(rep.getIdentityProviderMappers(), identityProviderMappers));
        return this;
    }

    public RealmBuilder registrationEmailAsUsername(boolean registrationEmailAsUsername) {
        rep.setRegistrationEmailAsUsername(registrationEmailAsUsername);
        return this;
    }

    public RealmBuilder registrationAllowed(boolean allowed) {
        rep.setRegistrationAllowed(allowed);
        return this;
    }

    public RealmBuilder verifyEmail(boolean verifyEmail) {
        rep.setVerifyEmail(verifyEmail);
        return this;
    }

    public RealmBuilder editUsernameAllowed(boolean allowed) {
        rep.setEditUsernameAllowed(allowed);
        return this;
    }

    public RealmBuilder defaultSignatureAlgorithm(String algorithm) {
        Objects.requireNonNull(algorithm, "algorithm cannot be null");
        rep.setDefaultSignatureAlgorithm(algorithm);
        return this;
    }

    public RealmBuilder adminPermissionsEnabled(boolean enabled) {
        rep.setAdminPermissionsEnabled(enabled);
        return this;
    }

    public RealmBuilder eventsEnabled(boolean enabled) {
        rep.setEventsEnabled(enabled);
        return this;
    }

    public RealmBuilder adminEventsEnabled(boolean enabled) {
        rep.setAdminEventsEnabled(enabled);
        return this;
    }

    public RealmBuilder adminEventsDetailsEnabled(boolean enabled) {
        rep.setAdminEventsDetailsEnabled(enabled);
        return this;
    }

    public RealmBuilder enabledEventTypes(String... enabledEventTypes) {
        Objects.requireNonNull(enabledEventTypes, "enabledEventTypes cannot be null");
        rep.setEnabledEventTypes(combine(rep.getEnabledEventTypes(), enabledEventTypes));
        return this;
    }

    public RealmBuilder setEnabledEventTypes(List<String> enabledEventTypes) {
        rep.setEnabledEventTypes(enabledEventTypes);
        return this;
    }

    public RealmBuilder eventsListeners(String... eventListeners) {
        Objects.requireNonNull(eventListeners, "eventListeners cannot be null");
        rep.setEventsListeners(combine(rep.getEventsListeners(), eventListeners));
        return this;
    }

    public RealmBuilder removeEventListeners(String... eventListeners) {
        rep.setEventsListeners(removeValues(rep.getEventsListeners(), eventListeners));
        return this;
    }

    public RealmBuilder setEventsListeners(List<String> eventListeners) {
        rep.setEventsListeners(eventListeners);
        return this;
    }

    public RealmBuilder eventsExpiration(long eventsExpiration) {
        rep.setEventsExpiration(eventsExpiration);
        return this;
    }

    public RealmBuilder internationalizationEnabled(boolean enabled) {
        rep.setInternationalizationEnabled(enabled);
        return this;
    }

    public RealmBuilder supportedLocales(String... supportedLocales) {
        Objects.requireNonNull(supportedLocales, "supportedLocales cannot be null");
        rep.setSupportedLocales(combine(rep.getSupportedLocales(), supportedLocales));
        return this;
    }

    public RealmBuilder defaultLocale(String locale) {
        Objects.requireNonNull(locale, "locale cannot be null");
        rep.setDefaultLocale(locale);
        return this;
    }

    public RealmBuilder smtp(String host, int port, String from) {
        Objects.requireNonNull(from, "from cannot be null");
        Objects.requireNonNull(host, "host cannot be null");
        Map<String, String> config = new HashMap<>();
        config.put("host", host);
        config.put("port", Integer.toString(port));
        config.put("from", from);
        rep.setSmtpServer(config);
        return this;
    }

    public RealmBuilder organizationsEnabled(boolean enabled) {
        rep.setOrganizationsEnabled(enabled);
        return this;
    }

    public RealmBuilder revokeRefreshToken(boolean enabled) {
        rep.setRevokeRefreshToken(enabled);
        return this;
    }

    public RealmBuilder refreshTokenMaxReuse(Integer refreshTokenMaxReuse) {
        Objects.requireNonNull(refreshTokenMaxReuse, "refreshTokenMaxReuse cannot be null");
        rep.setRefreshTokenMaxReuse(refreshTokenMaxReuse);
        return this;
    }

    public RealmBuilder accessTokenLifespan(int accessTokenLifespan) {
        rep.setAccessTokenLifespan(accessTokenLifespan);
        return this;
    }

    public RealmBuilder ssoSessionIdleTimeout(Integer ssoSessionIdleTimeout) {
        Objects.requireNonNull(ssoSessionIdleTimeout, "ssoSessionIdleTimeout cannot be null");
        rep.setSsoSessionIdleTimeout(ssoSessionIdleTimeout);
        return this;
    }

    public RealmBuilder ssoSessionIdleTimeoutRememberMe(Integer ssoSessionIdleTimeoutRememberMe) {
        Objects.requireNonNull(ssoSessionIdleTimeoutRememberMe, "ssoSessionIdleTimeoutRememberMe cannot be null");
        rep.setSsoSessionIdleTimeoutRememberMe(ssoSessionIdleTimeoutRememberMe);
        return this;
    }

    public RealmBuilder ssoSessionMaxLifespan(Integer ssoSessionMaxLifespan) {
        Objects.requireNonNull(ssoSessionMaxLifespan, "ssoSessionMaxLifespan cannot be null");
        rep.setSsoSessionMaxLifespan(ssoSessionMaxLifespan);
        return this;
    }

    public RealmBuilder ssoSessionMaxLifespanRememberMe(Integer ssoSessionMaxLifespanRememberMe) {
        Objects.requireNonNull(ssoSessionMaxLifespanRememberMe, "ssoSessionMaxLifespanRememberMe cannot be null");
        rep.setSsoSessionMaxLifespanRememberMe(ssoSessionMaxLifespanRememberMe);
        return this;
    }

    public RealmBuilder clientSessionMaxLifespan(Integer clientSessionMaxLifespan) {
        Objects.requireNonNull(clientSessionMaxLifespan, "clientSessionMaxLifespan cannot be null");
        rep.setClientSessionMaxLifespan(clientSessionMaxLifespan);
        return this;
    }

    public RealmBuilder offlineSessionIdleTimeout(int offlineSessionIdleTimeout) {
        rep.setOfflineSessionIdleTimeout(offlineSessionIdleTimeout);
        return this;
    }

    public RealmBuilder offlineSessionMaxLifespan(int offlineSessionMaxLifespan) {
        rep.setOfflineSessionMaxLifespan(offlineSessionMaxLifespan);
        return this;
    }

    public RealmBuilder offlineSessionMaxLifespanEnabled(boolean offlineSessionMaxLifespanEnabled) {
        rep.setOfflineSessionMaxLifespanEnabled(offlineSessionMaxLifespanEnabled);
        return this;
    }

    public RealmBuilder accessCodeLifespan(int accessCodeLifespan) {
        rep.setAccessCodeLifespan(accessCodeLifespan);
        return this;
    }

    public RealmBuilder accessCodeLifespanUserAction(int accessCodeLifespanUserAction) {
        rep.setAccessCodeLifespanUserAction(accessCodeLifespanUserAction);
        return this;
    }

    public RealmBuilder clientSessionIdleTimeout(Integer clientSessionIdleTimeout) {
        Objects.requireNonNull(clientSessionIdleTimeout, "clientSessionIdleTimeout cannot be null");
        rep.setClientSessionIdleTimeout(clientSessionIdleTimeout);
        return this;
    }

    public RealmBuilder clientSessionMaxLifespan(int clientSessionMaxLifespan) {
        rep.setClientSessionMaxLifespan(clientSessionMaxLifespan);
        return this;
    }

    public RealmBuilder clientOfflineSessionIdleTimeout(int clientOfflineSessionIdleTimeout) {
        rep.setClientOfflineSessionIdleTimeout(clientOfflineSessionIdleTimeout);
        return this;
    }

    public RealmBuilder clientOfflineSessionMaxLifespan(int clientOfflineSessionMaxLifespan) {
        rep.setClientOfflineSessionMaxLifespan(clientOfflineSessionMaxLifespan);
        return this;
    }

    public RealmBuilder notBefore(int i) {
        rep.setNotBefore(i);
        return this;
    }

    public RealmBuilder otpDigits(int i) {
        rep.setOtpPolicyDigits(i);
        return this;
    }

    public RealmBuilder otpPeriod(int i) {
        rep.setOtpPolicyPeriod(i);
        return this;
    }

    public RealmBuilder otpType(String type) {
        Objects.requireNonNull(type, "type cannot be null");
        rep.setOtpPolicyType(type);
        return this;
    }

    public RealmBuilder otpAlgorithm(String algorithm) {
        rep.setOtpPolicyAlgorithm(algorithm);
        return this;
    }

    public RealmBuilder otpInitialCounter(int i) {
        rep.setOtpPolicyInitialCounter(i);
        return this;
    }

    public RealmBuilder otpLookAheadWindow(int i) {
        rep.setOtpPolicyLookAheadWindow(i);
        return this;
    }

    public RealmBuilder passwordPolicy(String passwordPolicy) {
        Objects.requireNonNull(passwordPolicy, "passwordPolicy cannot be null");
        rep.setPasswordPolicy(passwordPolicy);
        return this;
    }

    public RealmBuilder bruteForceProtected(boolean enabled) {
        rep.setBruteForceProtected(enabled);
        return this;
    }

    public RealmBuilder failureFactor(int count) {
        rep.setFailureFactor(count);
        return this;
    }

    public RealmBuilder duplicateEmailsAllowed(boolean allowed) {
        rep.setDuplicateEmailsAllowed(allowed);
        return this;
    }

    public RealmBuilder sslRequired(String sslRequired) {
        Objects.requireNonNull(sslRequired, "sslRequired cannot be null");
        rep.setSslRequired(sslRequired);
        return this;
    }

    public RealmBuilder setRememberMe(boolean enabled) {
        rep.setRememberMe(enabled);
        return this;
    }

    public RealmBuilder resetPasswordAllowed(boolean allowed) {
        rep.setResetPasswordAllowed(allowed);
        return this;
    }

    public RealmBuilder resetClientPolicies() {
        rep.setParsedClientPolicies(null);
        return this;
    }

    public RealmBuilder clientPolicy(ClientPolicyRepresentation clientPolicyRep) {
        Objects.requireNonNull(clientPolicyRep, "clientPolicyRep cannot be null");
        ClientPoliciesRepresentation clientPolicies = rep.getParsedClientPolicies();
        if (clientPolicies == null) {
            clientPolicies = new ClientPoliciesRepresentation();
        }
        List<ClientPolicyRepresentation> policies = clientPolicies.getPolicies();
        policies.add(clientPolicyRep);
        rep.setParsedClientPolicies(clientPolicies);
        return this;
    }

    public RealmBuilder resetClientProfiles() {
        rep.setParsedClientProfiles(null);
        return this;
    }

    public RealmBuilder clientProfile(ClientProfileRepresentation clientProfileRep) {
        Objects.requireNonNull(clientProfileRep, "clientProfileRep cannot be null");
        ClientProfilesRepresentation clientProfiles = rep.getParsedClientProfiles();
        if (clientProfiles == null) {
            clientProfiles = new ClientProfilesRepresentation();
        }
        List<ClientProfileRepresentation> profiles = clientProfiles.getProfiles();
        profiles.add(clientProfileRep);
        rep.setParsedClientProfiles(clientProfiles);
        return this;
    }

    public RealmBuilder browserFlow(String browserFlow) {
        Objects.requireNonNull(browserFlow, "browserFlow cannot be null");
        rep.setBrowserFlow(browserFlow);
        return this;
    }

    public RealmBuilder requiredActions(RequiredActionProviderRepresentation... requiredActions) {
        Objects.requireNonNull(requiredActions, "requiredActions cannot be null");
        rep.setRequiredActions(combine(rep.getRequiredActions(), requiredActions));
        return this;
    }

    public RealmBuilder verifiableCredentialsEnabled(boolean enabled) {
        rep.setVerifiableCredentialsEnabled(enabled);
        return this;
    }

    public RealmBuilder webAuthnPolicySignatureAlgorithms(List<String> algorithms) {
        Objects.requireNonNull(algorithms, "algorithms cannot be null");
        rep.setWebAuthnPolicySignatureAlgorithms(algorithms);
        return this;
    }

    public RealmBuilder webAuthnPolicyAttestationConveyancePreference(String preference) {
        Objects.requireNonNull(preference, "preference cannot be null");
        rep.setWebAuthnPolicyAttestationConveyancePreference(preference);
        return this;
    }

    public RealmBuilder webAuthnPolicyAuthenticatorAttachment(String attachment) {
        Objects.requireNonNull(attachment, "attachment cannot be null");
        rep.setWebAuthnPolicyAuthenticatorAttachment(attachment);
        return this;
    }

    public RealmBuilder webAuthnPolicyRequireResidentKey(String residentKey) {
        Objects.requireNonNull(residentKey, "residentKey cannot be null");
        rep.setWebAuthnPolicyRequireResidentKey(residentKey);
        return this;
    }

    public RealmBuilder webAuthnPolicyUserVerificationRequirement(String requirement) {
        Objects.requireNonNull(requirement, "requirement cannot be null");
        rep.setWebAuthnPolicyUserVerificationRequirement(requirement);
        return this;
    }

    public RealmBuilder webAuthnPolicyRpEntityName(String entityName) {
        Objects.requireNonNull(entityName, "entityName cannot be null");
        rep.setWebAuthnPolicyRpEntityName(entityName);
        return this;
    }

    public RealmBuilder webAuthnPolicyRpId(String rpId) {
        Objects.requireNonNull(rpId, "rpId cannot be null");
        rep.setWebAuthnPolicyRpId(rpId);
        return this;
    }

    public RealmBuilder webAuthnPolicyCreateTimeout(Integer timeout) {
        Objects.requireNonNull(timeout, "timeout cannot be null");
        rep.setWebAuthnPolicyCreateTimeout(timeout);
        return this;
    }

    public RealmBuilder webAuthnPolicyAvoidSameAuthenticatorRegister(Boolean register) {
        Objects.requireNonNull(register, "register cannot be null");
        rep.setWebAuthnPolicyAvoidSameAuthenticatorRegister(register);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessSignatureAlgorithms(List<String> algorithms) {
        rep.setWebAuthnPolicySignatureAlgorithms(algorithms);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessAttestationConveyancePreference(String preference) {
        rep.setWebAuthnPolicyPasswordlessAttestationConveyancePreference(preference);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessAuthenticatorAttachment(String attachment) {
        rep.setWebAuthnPolicyPasswordlessAuthenticatorAttachment(attachment);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessRequireResidentKey(String residentKey) {
        rep.setWebAuthnPolicyPasswordlessRequireResidentKey(residentKey);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessUserVerificationRequirement(String requirement) {
        rep.setWebAuthnPolicyPasswordlessUserVerificationRequirement(requirement);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessRpEntityName(String entityName) {
        rep.setWebAuthnPolicyPasswordlessRpEntityName(entityName);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessCreateTimeout(Integer timeout) {
        rep.setWebAuthnPolicyPasswordlessCreateTimeout(timeout);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessAvoidSameAuthenticatorRegister(Boolean register) {
        rep.setWebAuthnPolicyPasswordlessAvoidSameAuthenticatorRegister(register);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessPasskeysEnabled(Boolean enabled) {
        rep.setWebAuthnPolicyPasswordlessPasskeysEnabled(enabled);
        return this;
    }

    public RealmBuilder webAuthnPolicyPasswordlessMediation(String mediation) {
        Objects.requireNonNull(mediation, "mediation cannot be null");
        rep.setWebAuthnPolicyPasswordlessMediation(mediation);
        return this;
    }

    public RealmBuilder webAuthnPolicyAcceptableAaguids(List<String> aaguids) {
        Objects.requireNonNull(aaguids, "aaguids cannot be null");
        rep.setWebAuthnPolicyAcceptableAaguids(aaguids);
        return this;
    }

    public RealmBuilder scimEnabled(boolean enabled) {
        rep.setScimApiEnabled(enabled);
        return this;
    }

    public RealmBuilder attribute(String key, String value) {
        Objects.requireNonNull(value, "value cannot be null");
        Objects.requireNonNull(key, "key cannot be null");
        rep.setAttributes(createIfNull(rep.getAttributes(), HashMap::new));
        rep.getAttributes().put(key, value);
        return this;
    }

    public RealmBuilder attributes(RealmAttributesBuilder attributes) {
        Objects.requireNonNull(attributes, "attributes cannot be null");
        combineMap(rep.getAttributes(), attributes.build());
        return this;
    }

    public RealmBuilder clientScopes(ClientScopeRepresentation... clientScopes) {
        Objects.requireNonNull(clientScopes, "clientScopes cannot be null");
        rep.setClientScopes(combine(rep.getClientScopes(), clientScopes));
        return this;
    }

    public RealmBuilder clientScopes(ClientScopeBuilder... clientScopes) {
        rep.setClientScopes(combine(rep.getClientScopes(), clientScopes));
        return this;
    }

    /**
     * Best practice is to use other convenience methods when configuring a realm, but while the framework is under
     * active development there may not be a way to perform all updates required. In these cases this method allows
     * applying any changes to the underlying representation.
     *
     * @param update
     * @return this
     * @deprecated
     */
    public RealmBuilder update(RealmUpdate... update) {
        Objects.requireNonNull(update, "update cannot be null");
        Arrays.stream(update).forEach(u -> u.update(rep));
        return this;
    }

    public RealmRepresentation build() {
        return rep;
    }

    public interface RealmUpdate {

        void update(RealmRepresentation realm);

    }

}

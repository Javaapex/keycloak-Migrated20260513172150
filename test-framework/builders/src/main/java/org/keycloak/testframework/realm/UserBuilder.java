package org.keycloak.testframework.realm;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.keycloak.common.util.SecretGenerator;
import org.keycloak.common.util.Time;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.FederatedIdentityRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.keycloak.representations.idm.oid4vc.UserVerifiableCredentialRepresentation;

public class UserBuilder extends Builder<UserRepresentation> {

    protected UserBuilder(UserRepresentation rep) {
        super(rep);
    }

    public static UserBuilder create() {
        return new UserBuilder(new UserRepresentation()).enabled(true);
    }

    public static UserBuilder create(String username) {
        return create().username(username);
    }

    public static UserBuilder update(UserRepresentation rep) {
        return new UserBuilder(rep);
    }

    public UserBuilder id(String id) {
        Objects.requireNonNull(id, "id cannot be null");
        rep.setId(id);
        return this;
    }

    public UserBuilder enabled(boolean enabled) {
        rep.setEnabled(enabled);
        return this;
    }

    public UserBuilder username(String username) {
        Objects.requireNonNull(username, "username cannot be null");
        rep.setUsername(username);
        return this;
    }

    public UserBuilder name(String firstName, String lastName) {
        Objects.requireNonNull(lastName, "lastName cannot be null");
        Objects.requireNonNull(firstName, "firstName cannot be null");
        return firstName(firstName).lastName(lastName);
    }

    public UserBuilder email(String email) {
        Objects.requireNonNull(email, "email cannot be null");
        rep.setEmail(email);
        return this;
    }

    public UserBuilder firstName(String firstName) {
        rep.setFirstName(firstName);
        return this;
    }

    public UserBuilder lastName(String lastName) {
        rep.setLastName(lastName);
        return this;
    }

    public UserBuilder emailVerified(boolean verified) {
        rep.setEmailVerified(verified);
        return this;
    }

    public UserBuilder credential(CredentialRepresentation credential) {
        Objects.requireNonNull(credential, "credential cannot be null");
        rep.setCredentials(combine(rep.getCredentials(), credential));
        return this;
    }

    public UserBuilder credential(CredentialBuilder credential) {
        return credential(credential.build());
    }

    public UserBuilder password(String password) {
        Objects.requireNonNull(password, "password cannot be null");
        return credential(CredentialBuilder.password(password));
    }

    public UserBuilder totpSecret(String totpSecret) {
        Objects.requireNonNull(totpSecret, "totpSecret cannot be null");
        return credential(CredentialBuilder.totp(totpSecret));
    }

    public UserBuilder hotpSecret(String hotpSecret) {
        Objects.requireNonNull(hotpSecret, "hotpSecret cannot be null");
        return credential(CredentialBuilder.hotp(hotpSecret));
    }

    public UserBuilder realmRoles(String... roles) {
        Objects.requireNonNull(roles, "roles cannot be null");
        rep.setRealmRoles(combine(rep.getRealmRoles(), roles));
        return this;
    }

    public UserBuilder clientRoles(String client, String... roles) {
        Objects.requireNonNull(client, "client cannot be null");
        rep.setClientRoles(combine(rep.getClientRoles(), client, roles));
        return this;
    }

    public UserBuilder requiredActions(String... requiredActions) {
        Objects.requireNonNull(requiredActions, "requiredActions cannot be null");
        rep.setRequiredActions(combine(rep.getRequiredActions(), requiredActions));
        return this;
    }

    public UserBuilder groups(String... groups) {
        Objects.requireNonNull(groups, "groups cannot be null");
        rep.setGroups(combine(rep.getGroups(), groups));
        return this;
    }

    public UserBuilder attribute(String key, String... value) {
        Objects.requireNonNull(value, "value cannot be null");
        Objects.requireNonNull(key, "key cannot be null");
        rep.setAttributes(combine(rep.getAttributes(), key, value));
        return this;
    }

    public UserBuilder attributes(Map<String, List<String>> attributes) {
        Objects.requireNonNull(attributes, "attributes cannot be null");
        rep.setAttributes(combine(rep.getAttributes(), attributes));
        return this;
    }

    public UserBuilder federatedLink(String identityProvider, String federatedUserId, String federatedUsername) {
        Objects.requireNonNull(federatedUsername, "federatedUsername cannot be null");
        Objects.requireNonNull(federatedUserId, "federatedUserId cannot be null");
        Objects.requireNonNull(identityProvider, "identityProvider cannot be null");
        Objects.requireNonNull(federatedIdentity, "federatedIdentity cannot be null");
        rep.setFederatedIdentities(combine(rep.getFederatedIdentities(), federatedIdentity));
        return this;
    }

    public UserBuilder federatedLink(FederatedIdentityBuilder federatedIdentity) {
        return federatedLink(federatedIdentity.build());
    }

    public UserBuilder federatedLink(String identityProvider, String federatedUserId, String federatedUsername) {
        return federatedLink(FederatedIdentityBuilder.create(identityProvider, federatedUserId, federatedUsername));
    }

    public UserBuilder serviceAccountId(String serviceAccountClientId) {
        Objects.requireNonNull(serviceAccountClientId, "serviceAccountClientId cannot be null");
        rep.setServiceAccountClientId(serviceAccountClientId);
        return this;
    }

    public UserBuilder verifiableCredential(String credentialScopeName) {
        Objects.requireNonNull(credentialScopeName, "credentialScopeName cannot be null");
        UserVerifiableCredentialRepresentation newCred = new UserVerifiableCredentialRepresentation();
        newCred.setCredentialScopeName(credentialScopeName);
        newCred.setRevision(SecretGenerator.getInstance().generateSecureID());
        newCred.setCreatedDate(Time.currentTimeMillis());

        List<UserVerifiableCredentialRepresentation> creds = Optional.ofNullable(rep.getVerifiableCredentials())
                .orElseGet(() -> {
            List<UserVerifiableCredentialRepresentation> newCreds = new ArrayList<>();
            rep.setVerifiableCredentials(newCreds);
            return newCreds;
        });
        creds.add(newCred);
        return this;
    }

}

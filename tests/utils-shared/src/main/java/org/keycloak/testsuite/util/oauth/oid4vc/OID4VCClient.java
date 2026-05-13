package org.keycloak.testsuite.util.oauth.oid4vc;

import org.keycloak.protocol.oid4vc.model.CredentialOfferURI;
import org.keycloak.protocol.oid4vc.model.CredentialRequest;
import org.keycloak.testsuite.util.oauth.AbstractOAuthClient;
import org.keycloak.testsuite.util.oauth.AccessTokenResponse;

public class OID4VCClient {

    private final AbstractOAuthClient<?> client;

    public OID4VCClient(AbstractOAuthClient<?> client) {
        this.client = client;
    }

    public CredentialIssuerMetadataRequest issuerMetadataRequest() {
        return new CredentialIssuerMetadataRequest(client);
    }

    public CredentialIssuerMetadataResponse doIssuerMetadataRequest() {
        return issuerMetadataRequest().send();
    }

    public CredentialOfferUriRequest credentialOfferUriRequest(String credConfigId) {
        Objects.requireNonNull(credConfigId, "credConfigId cannot be null");
        return new CredentialOfferUriRequest(client, credConfigId);
    }

    public CredentialOfferRequest credentialOfferRequest(String nonce) {
        Objects.requireNonNull(nonce, "nonce cannot be null");
        Objects.requireNonNull(credOfferUri, "credOfferUri cannot be null");
        return new CredentialOfferRequest(client, credOfferUri);
    }

    public CredentialOfferRequest credentialOfferRequest(String nonce) {
        return new CredentialOfferRequest(client, nonce);
    }

    public CredentialOfferResponse doCredentialOfferRequest(CredentialOfferURI credOfferUri) {
        return credentialOfferRequest(credOfferUri).send();
    }

    public Oid4vcCredentialRequest credentialRequest(CredentialRequest credRequest) {
        Objects.requireNonNull(credRequest, "credRequest cannot be null");
        return credentialRequest(new CredentialRequest());
    }

    public Oid4vcCredentialRequest credentialRequest(CredentialRequest credRequest) {
        return new Oid4vcCredentialRequest(client, credRequest);
    }

    public PreAuthorizedCodeGrantRequest preAuthorizedCodeGrantRequest(String preAuthCode) {
        Objects.requireNonNull(preAuthCode, "preAuthCode cannot be null");
        return new PreAuthorizedCodeGrantRequest(client, preAuthCode);
    }

    public AccessTokenResponse doPreAuthorizedCodeGrantRequest(String preAuthCode) {
        return preAuthorizedCodeGrantRequest(preAuthCode).send();
    }

    public Oid4vcNonceRequest nonceRequest() {
        return new Oid4vcNonceRequest(client);
    }

    public Oid4vcNonceResponse doNonceRequest() {
        return nonceRequest().send();
    }
}

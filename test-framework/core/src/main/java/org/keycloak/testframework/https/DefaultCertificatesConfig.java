package org.keycloak.testframework.https;

public class DefaultCertificatesConfig implements CertificatesConfig {

    @Override
    public CertificatesConfigBuilder configure(CertificatesConfigBuilder config) {
        Objects.requireNonNull(config, "config cannot be null");
        return config;
    }
}

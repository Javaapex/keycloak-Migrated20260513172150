package org.keycloak.crypto.def.test;

import org.keycloak.common.util.Environment;
import org.keycloak.jose.jwk.AKPJWKTest;

import org.junit.Assume;
import org.junit.jupiter.api.BeforeEach;
public class DefaultCryptoAKPJWKTest extends AKPJWKTest {

    @BeforeEach
    public void before() {
        Assume.assumeFalse("Java is in FIPS mode. Skipping the test.", Environment.isJavaInFipsMode());
    }

}

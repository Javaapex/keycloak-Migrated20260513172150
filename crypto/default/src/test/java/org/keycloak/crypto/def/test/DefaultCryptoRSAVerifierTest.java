package org.keycloak.crypto.def.test;

import org.keycloak.RSAVerifierTest;
import org.keycloak.common.util.Environment;

import org.junit.Assume;
import org.junit.jupiter.api.BeforeEach;
/**
 * Test with bouncycastle security provider
 * 
 */
public class DefaultCryptoRSAVerifierTest extends RSAVerifierTest {

    @BeforeEach
    public void before() {
        // Run this test just if java is not in FIPS mode
        Assume.assumeFalse("Java is in FIPS mode. Skipping the test.", Environment.isJavaInFipsMode());
    }
}

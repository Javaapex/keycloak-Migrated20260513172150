package org.keycloak.crypto.def.test.sdjwt;

import org.keycloak.common.util.Environment;
import org.keycloak.sdjwt.sdjwtvp.SdJwtKeyBindingTest;

import org.junit.Assume;
import org.junit.jupiter.api.BeforeEach;
public class DefaultCryptoSdJwtKeyBindingTest extends SdJwtKeyBindingTest {

    @BeforeEach
    public void before() {
        // Run this test just if java is not in FIPS mode
        Assume.assumeFalse("Java is in FIPS mode. Skipping the test.", Environment.isJavaInFipsMode());
    }
}

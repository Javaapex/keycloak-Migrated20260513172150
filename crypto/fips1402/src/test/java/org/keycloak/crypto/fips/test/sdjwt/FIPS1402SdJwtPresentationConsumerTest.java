package org.keycloak.crypto.fips.test.sdjwt;

import org.keycloak.common.util.Environment;
import org.keycloak.sdjwt.consumer.SdJwtPresentationConsumerTest;

import org.junit.Assume;
import org.junit.jupiter.api.BeforeEach;
public class FIPS1402SdJwtPresentationConsumerTest extends SdJwtPresentationConsumerTest {

    @BeforeEach
    public void before() {
        // Run this test just if java is not in FIPS mode
        Assume.assumeFalse("Java is in FIPS mode. Skipping the test.", Environment.isJavaInFipsMode());
    }
}

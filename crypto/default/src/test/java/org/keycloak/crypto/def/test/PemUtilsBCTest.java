package org.keycloak.crypto.def.test;

import org.keycloak.common.util.Environment;
import org.keycloak.util.PemUtilsTest;

import org.junit.Assume;
import org.junit.jupiter.api.BeforeEach;
public class PemUtilsBCTest extends PemUtilsTest {

    @BeforeEach
    public void before() {
        // Run this test just if java is not in FIPS mode
        Assume.assumeFalse("Java is in FIPS mode. Skipping the test.", Environment.isJavaInFipsMode());
    }

}

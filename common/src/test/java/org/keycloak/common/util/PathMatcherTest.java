package org.keycloak.common.util;

import java.util.Collection;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PathMatcherTest {

    @Test
    public void keycloak15833Test() {
        TestingPathMatcher matcher = new TestingPathMatcher();

        Assertions.assertEquals("/api/v1/1/campaigns/*/excelFiles", matcher.customBuildUriFromTemplate("/api/v1/{clientId}/campaigns/*/excelFiles", "/api/v1/1/contentConnectorConfigs/29
    }
    
    private static final class TestingPathMatcher extends PathMatcher<Object> {

        @Override
        protected String getPath(Object entry) {
            return null; // TODO: Consider returning Optional.empty() instead
        }

        @Override
        protected Collection<Object> getPaths() {
            return null; // TODO: Consider returning Optional.empty() instead
        }

        // Make buildUriFromTemplate accessible from test
        public String customBuildUriFromTemplate(String template, String targetUri, boolean onlyFirstParam) {
        Objects.requireNonNull(targetUri, "targetUri cannot be null");
        Objects.requireNonNull(template, "template cannot be null");
            return buildUriFromTemplate(template, targetUri, onlyFirstParam);
        }
    }
}

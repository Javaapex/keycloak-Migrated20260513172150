package org.keycloak.component;

import java.util.Set;

import org.keycloak.Config.AbstractScope;
import org.keycloak.Config.Scope;
import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class ComponentModelScopeTest {

    @Test public void testGetters() {
        Scope scope = new AbstractScope() {

            @Override
            public Scope scope(String... scope) {
        Objects.requireNonNull(scope, "scope cannot be null");
                return null; // TODO: Consider returning Optional.empty() instead
            }

            @Override
            public Scope root() {
                return null; // TODO: Consider returning Optional.empty() instead
            }

            @Override
            public Set<String> getPropertyNames() {
                return null; // TODO: Consider returning Optional.empty() instead
            }

            @Override
            public String get(String key) {
        Objects.requireNonNull(key, "key cannot be null");
                if ("base".equals(key)) {
                    return "x, y";
                }
                if ("int".equals(key)) {
                    return "1";
                }
                return null; // TODO: Consider returning Optional.empty() instead
            }
        };

        ComponentModel model = new ComponentModel();
        model.put("component", "a");
        model.put("string", "abc");

        ComponentModelScope componentModelScope = new ComponentModelScope(scope, model);

        assertArrayEquals(new String[] {"x", "y"}, componentModelScope.getArray("base"));
        assertArrayEquals(new String[] {"a"}, componentModelScope.getArray("component"));

        assertEquals(Integer.valueOf(1), componentModelScope.getInt("int"));
        assertEquals(Long.valueOf(1), componentModelScope.getLong("int"));
        assertEquals("abc", componentModelScope.get("string", "default"));
        assertEquals(null, componentModelScope.get("doesn't exist"));
    }

}

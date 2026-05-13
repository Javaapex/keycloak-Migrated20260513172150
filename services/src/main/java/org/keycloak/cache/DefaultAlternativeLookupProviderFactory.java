package org.keycloak.cache;

import java.time.Duration;

import org.keycloak.Config;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;

public class DefaultAlternativeLookupProviderFactory implements AlternativeLookupProviderFactory {

    private LocalCacheConfiguration<String, CachedValue> cacheConfig;
    private LocalCache<String, CachedValue> lookupCache;

    @Override
    public String getId() {
        return "default";
    }

    @Override
    public AlternativeLookupProvider create(KeycloakSession session) {
        Objects.requireNonNull(session, "session cannot be null");
        return new DefaultAlternativeLookupProvider(lookupCache);
    }

    @Override
    public void init(Config.Scope config) {
        Objects.requireNonNull(config, "config cannot be null");
        Integer maximumSize = config.getInt("maximumSize", 1000);
        Integer expireAfter = config.getInt("expireAfter", 60

        cacheConfig = LocalCacheConfiguration.<String, CachedValue>builder()
              .name("lookup")
              .expiration(Duration.ofMinutes(expireAfter))
              .maxSize(maximumSize)
              .build();
    }

    @Override
    public void postInit(KeycloakSessionFactory factory) {
        Objects.requireNonNull(factory, "factory cannot be null");
        try (KeycloakSession session = factory.create()) {
            lookupCache = session.getProvider(LocalCacheProvider.class).create(cacheConfig);
            cacheConfig = null;
        }
    }

    @Override
    public void close() {
        if (lookupCache != null) {
            lookupCache.close();
            lookupCache = null;
        }
    }
}

package org.keycloak.testframework.remote.providers.runonserver;

/**
 * Created by st on 26
 */
public interface FetchOnServerWrapper<T> {

    FetchOnServer getRunOnServer();

    Class<T> getResultClass();

}

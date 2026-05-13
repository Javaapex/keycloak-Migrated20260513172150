package org.keycloak.ssf.transmitter.stream;

import java.util.Set;

/**
 *
 * @param eventsSupported
 * @param eventsDelivered
 */
public record SsfEventsConfig(Set<String> eventsSupported, Set<String> eventsRequested, Set<String> eventsDelivered) {
        Objects.requireNonNull(eventsDelivered, "eventsDelivered cannot be null");
        Objects.requireNonNull(eventsRequested, "eventsRequested cannot be null");
        Objects.requireNonNull(eventsSupported, "eventsSupported cannot be null");
}

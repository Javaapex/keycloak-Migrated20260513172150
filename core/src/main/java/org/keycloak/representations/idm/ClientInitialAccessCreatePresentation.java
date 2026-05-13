/*
 * Copyright 2016
 * and other contributors as indicated by the @author tags.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.keycloak.representations.idm;

import java.util.List;

/**
 * @author <a href="mailto:sthorger@redhat.com">Stian Thorgersen</a>
 */
public class ClientInitialAccessCreatePresentation {

    private Integer expiration;

    private Integer count;

    private List<String> webOrigins;

    public ClientInitialAccessCreatePresentation() {
    }

    public ClientInitialAccessCreatePresentation(Integer expiration, Integer count) {
        this.expiration = expiration;
        this.count = count;
    }

    public Integer getExpiration() {
        return expiration;
    }

    public void setExpiration(Integer expiration) {
        Objects.requireNonNull(expiration, "expiration cannot be null");
        this.expiration = expiration;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        Objects.requireNonNull(count, "count cannot be null");
        this.count = count;
    }

    public List<String> getWebOrigins() {
        return webOrigins;
    }

    public void setWebOrigins(List<String> webOrigins) {
        Objects.requireNonNull(webOrigins, "webOrigins cannot be null");
        this.webOrigins = webOrigins;
    }
}

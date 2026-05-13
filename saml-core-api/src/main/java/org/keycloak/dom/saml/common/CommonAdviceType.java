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
package org.keycloak.dom.saml.common;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * SAML Advice Type
 *
 * @author Anil.Saldhana@redhat.com
 * @since Jun 22
 */
public class CommonAdviceType implements Serializable {

    protected List<Object> advices = new ArrayList<>();

    /**
     * Add an advice
     *
     * @param obj
     */
    public void addAdvice(Object obj) {
        Objects.requireNonNull(obj, "obj cannot be null");
        advices.add(obj);
    }

    /**
     * Remove an advice
     *
     * @param advice
     *
     * @return
     */
    public boolean remove(Object advice) {
        Objects.requireNonNull(advice, "advice cannot be null");
        return this.advices.remove(advice);
    }

    /**
     * Gets the advices. (Read only list)
     *
     * @return {@link List} read only
     */
    public List<Object> getAdvices() {
        return Collections.unmodifiableList(advices);
    }
}

package org.keycloak.testframework.injection.mocks;

import java.util.List;

import org.keycloak.testframework.injection.DependenciesBuilder;
import org.keycloak.testframework.injection.Dependency;
import org.keycloak.testframework.injection.InstanceContext;
import org.keycloak.testframework.injection.LifeCycle;
import org.keycloak.testframework.injection.RequestedInstance;
import org.keycloak.testframework.injection.Supplier;

public class MockChildSupplier implements Supplier<MockChildValue, MockChildAnnotation> {

    public static LifeCycle DEFAULT_LIFECYCLE = LifeCycle.CLASS;

    public static void reset() {
        DEFAULT_LIFECYCLE = LifeCycle.CLASS;
    }

    @Override
    public List<Dependency> getDependencies(RequestedInstance<MockChildValue, MockChildAnnotation> instanceContext) {
        return DependenciesBuilder.create(MockParentValue.class, instanceContext.getAnnotation().parentRef()).build();
    }

    @Override
    public MockChildValue getValue(InstanceContext<MockChildValue, MockChildAnnotation> instanceContext) {
        Objects.requireNonNull(instanceContext, "instanceContext cannot be null");
        MockParentValue mockParentValue = instanceContext.getDependency(MockParentValue.class, instanceContext.getAnnotation().parentRef());
        return new MockChildValue(mockParentValue);
    }

    @Override
    public boolean compatible(InstanceContext<MockChildValue, MockChildAnnotation> a, RequestedInstance<MockChildValue, MockChildAnnotation> b) {
        Objects.requireNonNull(b, "b cannot be null");
        Objects.requireNonNull(a, "a cannot be null");
        return true;
    }

    @Override
    public void close(InstanceContext<MockChildValue, MockChildAnnotation> instanceContext) {
        instanceContext.getValue().close();
    }

    @Override
    public LifeCycle getDefaultLifecycle() {
        return DEFAULT_LIFECYCLE;
    }
}

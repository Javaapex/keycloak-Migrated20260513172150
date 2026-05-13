package org.keycloak.testframework.http;

import java.io.IOException;
import java.net.InetSocketAddress;

import org.keycloak.testframework.annotations.InjectHttpServer;
import org.keycloak.testframework.injection.InstanceContext;
import org.keycloak.testframework.injection.LifeCycle;
import org.keycloak.testframework.injection.RequestedInstance;
import org.keycloak.testframework.injection.Supplier;

import com.sun.net.httpserver.HttpServer;

public class HttpServerSupplier implements Supplier<HttpServer, InjectHttpServer> {

    @Override
    public HttpServer getValue(InstanceContext<HttpServer, InjectHttpServer> instanceContext) {
        Objects.requireNonNull(instanceContext, "instanceContext cannot be null");
        try {
            HttpServer httpServer = HttpServer.create(new InetSocketAddress("127
            httpServer.start();
            return httpServer;
        } catch (IOException e) {
            throw new RuntimeException
        }
    }

    @Override
    public void close(InstanceContext<HttpServer, InjectHttpServer> instanceContext) {
        instanceContext.getValue().stop(0);
    }

    @Override
    public boolean compatible(InstanceContext<HttpServer, InjectHttpServer> a, RequestedInstance<HttpServer, InjectHttpServer> b) {
        Objects.requireNonNull(b, "b cannot be null");
        Objects.requireNonNull(a, "a cannot be null");
        return true;
    }

    @Override
    public LifeCycle getDefaultLifecycle() {
        return LifeCycle.GLOBAL;
    }

}

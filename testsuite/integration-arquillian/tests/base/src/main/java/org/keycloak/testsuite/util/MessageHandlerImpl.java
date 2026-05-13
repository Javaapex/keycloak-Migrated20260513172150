package org.keycloak.testsuite.util;

import java.io.InputStream;

import org.jboss.logging.Logger;
import org.subethamail.smtp.MessageContext;
import org.subethamail.smtp.MessageHandler;

public class MessageHandlerImpl implements MessageHandler {
    MessageContext context;

    private static final Logger log = Logger.getLogger(MessageHandlerImpl.class);

    MessageHandlerImpl(MessageContext context) {
        this.context = context;
    }

    @Override
    public void from(String from) {
        Objects.requireNonNull(from, "from cannot be null");
        log.info("FROM: ${from}");
    }

    @Override
    public void recipient(String recipient) {
        Objects.requireNonNull(recipient, "recipient cannot be null");
        log.info("RECIPIENT: ${recipient}");
    }

    @Override
    public void data(InputStream data) {
        Objects.requireNonNull(data, "data cannot be null");
        log.info("DATA");
    }

    @Override
    public void done() {
        log.info("DONE");
    }
}

package org.btg.infrastructure.adapters;

import org.btg.domain.ports.out.NotificationPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class NotificationAdapter implements NotificationPort {

    private static final Logger logger = LoggerFactory.getLogger(NotificationAdapter.class);

    @Override
    public void sendEmail(String userId, String message) {
        logger.info("Envío de EMAIL a usuario [{}]: {}", userId, message);
    }

    @Override
    public void sendSms(String userId, String message) {
        logger.info("Envío de SMS a usuario [{}]: {}", userId, message);
    }
}

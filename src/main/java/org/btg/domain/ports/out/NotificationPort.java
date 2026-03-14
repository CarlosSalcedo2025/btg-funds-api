package org.btg.domain.ports.out;

public interface NotificationPort {
    void sendEmail(String userId, String message);
    void sendSms(String userId, String message);
}

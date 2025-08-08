package com.codewithhiru.store.usernotifications;

public interface NotificationService {
    void send(String message, String recipientEmail);
}

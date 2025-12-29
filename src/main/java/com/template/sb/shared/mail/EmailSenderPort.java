package com.template.sb.shared.mail;

public interface EmailSenderPort {
    void sendEmail(String to, String subject, String text);
}

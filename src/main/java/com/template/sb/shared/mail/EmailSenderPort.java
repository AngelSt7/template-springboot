package com.template.sb.shared.mail;

import java.util.Map;

public interface EmailSenderPort {
    void sendEmail(String to, String subject, String text);
    void sendHtmlEmail(String to, String subject, String templateName, Map<String, Object> variables);
}

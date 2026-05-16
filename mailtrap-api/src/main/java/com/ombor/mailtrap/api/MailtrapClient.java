package com.ombor.mailtrap.api;

/**
 * Interface defining the contract for sending emails via Mailtrap.
 */
public interface MailtrapClient {
    
    /**
     * Sends an email.
     *
     * @param request The email details including recipient, subject, and body.
     * @return true if email was sent successfully, false otherwise.
     */
    boolean sendEmail(EmailRequest request);

    /**
     * Convenience method to send an email without creating a DTO object manually.
     *
     * @param to      Recipient email address
     * @param subject Email subject
     * @param text    Email body content
     * @return true if email was sent successfully, false otherwise.
     */
    default boolean sendEmail(String to, String subject, String text) {
        return sendEmail(new EmailRequest(to, subject, text));
    }
}

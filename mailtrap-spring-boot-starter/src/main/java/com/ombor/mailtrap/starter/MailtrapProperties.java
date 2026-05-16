package com.ombor.mailtrap.starter;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "mailtrap")
public class MailtrapProperties {

    /**
     * Mailtrap Sandbox API Token
     */
    private String apiToken;

    /**
     * Mailtrap Inbox ID
     */
    private String inboxId;

    /**
     * Default From Email address
     */
    private String fromEmail = "noreply@ombor.com";

    public String getApiToken() {
        return apiToken;
    }

    public void setApiToken(String apiToken) {
        this.apiToken = apiToken;
    }

    public String getInboxId() {
        return inboxId;
    }

    public void setInboxId(String inboxId) {
        this.inboxId = inboxId;
    }

    public String getFromEmail() {
        return fromEmail;
    }

    public void setFromEmail(String fromEmail) {
        this.fromEmail = fromEmail;
    }
}

package com.ombor.mailtrap.starter;

import com.ombor.mailtrap.api.MailtrapClient;
import com.ombor.mailtrap.core.MailtrapClientImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnClass(MailtrapClientImpl.class)
@EnableConfigurationProperties(MailtrapProperties.class)
public class MailtrapAutoConfiguration {

    private final MailtrapProperties properties;

    public MailtrapAutoConfiguration(MailtrapProperties properties) {
        this.properties = properties;
    }

    @Bean
    @ConditionalOnMissingBean
    @ConditionalOnProperty(prefix = "mailtrap", name = {"api-token", "inbox-id"})
    public MailtrapClient mailtrapClient() {
        // Creates the core Java implementation and exposes it as a Spring Bean
        return new MailtrapClientImpl(
                properties.getApiToken(),
                properties.getInboxId(),
                properties.getFromEmail()
        );
    }
}

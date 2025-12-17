package com.ccms.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JwtConfig {
    @Value("")
    private String secret;

    @Value("")
    private long expiration;

    public String getSecret() { return secret; }
    public long getExpiration() { return expiration; }
}

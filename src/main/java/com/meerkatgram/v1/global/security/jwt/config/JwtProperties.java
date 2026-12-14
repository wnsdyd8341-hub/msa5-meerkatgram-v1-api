package com.meerkatgram.v1.global.security.jwt.config;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "jwt") // yaml에 작성한 경로 이름 작성
public record JwtProperties(
    String issuer,
    String type,
    int accessTokenExpiry,
    int refreshTokenExpiry,
    String headerKey,
    String scheme,
    String secret
) {
}

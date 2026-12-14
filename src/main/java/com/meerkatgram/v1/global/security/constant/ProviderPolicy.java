package com.meerkatgram.v1.global.security.constant;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 회원의 가입 경로
 */
@Getter
@RequiredArgsConstructor // 생성자 자동생성
public enum ProviderPolicy {
    NONE("NONE"),
    KAKAO("KAKAO"),
    GOOGLE("GOOGLE");

    private final String provider;
}

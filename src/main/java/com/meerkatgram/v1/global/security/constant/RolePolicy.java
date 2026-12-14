package com.meerkatgram.v1.global.security.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;


/**
 *  권한 일반유저 ,슈퍼유저 ,관리자
 */
@Getter
@RequiredArgsConstructor
public enum RolePolicy {
    NORMAL("NORMAL"),
    SUPER("SUPER");

    private final String role;
}

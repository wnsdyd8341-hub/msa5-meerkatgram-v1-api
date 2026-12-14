package com.meerkatgram.v1.global.security.jwt;

import com.meerkatgram.v1.global.security.constant.RolePolicy;
import com.meerkatgram.v1.global.security.jwt.config.JwtProperties;
import com.meerkatgram.v1.global.security.jwt.constant.TokenType;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component // 클래스 자체를 Bean으로 등록해둬서 사용해달라?  Bean이라는 어노테이션을 가지는애가 없슴
public class JwtProvider {
    private final JwtProperties jwtProperties;
    private final SecretKey secretKey;  // Jwt의 Signature 에 넣을값
    // 자바가 자동으로 관리해주는 Bean 객체가 아니라서 의존성주입이 안되서 아래처럼 쓴다

    public JwtProvider(JwtProperties jwtProperties){
        this.jwtProperties = jwtProperties;
        // env의 시크릿에 넣은값을 디코딩해서 원래 형태로 되돌리고 그 키로 암호화 객체 생성하는것?
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtProperties.secret()));
    }

    /**
     * API 요청에서 사용하는 Access Token 작성
     * @param userId 유저 PK
     * @param role 유저권한
     * @return 생성 된 Access Token
     */
    public String generateAccessToken(long userId, RolePolicy role){ // 유저Id , 권한
        return this.generateToken(userId, role,TokenType.ACCESS,jwtProperties.accessTokenExpiry());
    }

    /**
     * Access Token을 재발급 받을 때 사용하는 Refresh Token 생성
     * @param userId 유저 PK
     * @param role 유저권한
     * @return 생성 된 Refresh Token
     */
    public String generateRefreshToken(long userId, RolePolicy role){ // 유저Id , 권한
        return this.generateToken(userId, role,TokenType.REFRESH,jwtProperties.refreshTokenExpiry());
    }


    private String generateToken(long userId , RolePolicy role , TokenType tokenType , int expiry){
        return "aa";
    }

}

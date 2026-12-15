package com.meerkatgram.v1.global.security.jwt;

import com.meerkatgram.v1.global.error.constant.CustomErrorCode;
import com.meerkatgram.v1.global.error.custom.BusinessException;
import com.meerkatgram.v1.global.security.constant.RolePolicy;
import com.meerkatgram.v1.global.security.jwt.config.JwtProperties;
import com.meerkatgram.v1.global.security.jwt.constant.TokenType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

@Component // 클래스 자체를 Bean으로 등록해둬서 사용해달라?  Bean이라는 어노테이션을 가지는애가 없슴
public class JwtProvider {
    private final String TOKEN_TYPE_CLAIM = "token-type";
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
        Date now = new Date();

        return Jwts.builder()
            .header() // 헤더 셋팅 : 토큰의 알고리즘 , 토큰의 종류 같은걸 담고있슴 알고리즘은 자동으로 들어감
            .type(jwtProperties.type()) // 헤더에 셋팅하는 토큰 유형
            .and() // 헤더는 여기까지 아래부터는 payload
            .id(UUID.randomUUID().toString())  // UUID.randomUUID : 고유한 랜덤한 숫자   payload.jti 설정(토큰의 고유한 ID)
            .subject(String.valueOf(userId)) // payload.sub 설정 (유저를 특정할 수 있는 값)
            .issuer(jwtProperties.issuer()) // payload.iss 설정 (토큰 발급자)
            .issuedAt(now) // payload.iat 설정  (토큰 발급시간)
            .expiration(new Date(now.getTime()+expiry)) // payload.exp 설정(토큰 만료 시간)
            .claim("role",role) // private claim : 커스텀해서 넣는 값 payload.role 설정 (유저 권한)
            .claim(TOKEN_TYPE_CLAIM,tokenType) // payload.token-type 설정(토큰 유형)
            .signWith(this.secretKey) // 시그니쳐 설정
            .compact();


    }

    /**
     * Access Token을 검증하고 Claims 추출
     */
    public JwtPayloadDTO extractAccessTokenClaims(String token) {
        return this.extractClaims(token, TokenType.ACCESS);
    }

    /**
     * Refresh Token을 검증하고 Claims 추출
     */
    public JwtPayloadDTO extractRefreshTokenClaims(String token) {
        return this.extractClaims(token, TokenType.REFRESH);
    }

    /**
     * 서명과 만료 시간을 확인한 뒤 용도까지 확인
     *   - 하나라도 맞지 않으면 토큰 오류(`E04`)
     *   - 예외에 적은 문장은 로그용이며 응답에는 담지 않음
     */
    private JwtPayloadDTO extractClaims(String token, TokenType expectedType) {
        try {
            Claims claims = Jwts.parser() // JWT를 파싱하기 위한 준비
                .verifyWith(this.secretKey) // JWT의 시그니쳐를 암호화 할때 사용한 시크릿 키를 설정
                .build()
                .parseSignedClaims(token) // 토큰을 위변조 검증 & 클레임들을 추출해서 저장
                .getPayload() // 추출한 클레임들을 반환
                ;

            // 토큰 용도 확인
            if(!expectedType.name().equals(claims.get(TOKEN_TYPE_CLAIM, String.class))) {
                throw new BusinessException(CustomErrorCode.INVALID_TOKEN_ERROR, "토큰 종류가 맞지 않습니다.");
            }

            return JwtPayloadDTO.builder()
                .userId(Long.parseLong(claims.getSubject())) // JWT의 Sub에 담겨있는 값을 꺼내서 Long타입으로 userId에 넣어줌
                .role(claims.get("role", String.class))  // JWT의 권한을 문자열로 꺼내서 role에 넣어줌
                .build();

        } catch (ExpiredJwtException e) {
            throw new BusinessException(CustomErrorCode.INVALID_TOKEN_ERROR, "토큰이 만료됐습니다.");
        } catch (JwtException | IllegalArgumentException e) {
            throw new BusinessException(CustomErrorCode.INVALID_TOKEN_ERROR, "토큰 검증에 실패했습니다.");
        }
    }
}

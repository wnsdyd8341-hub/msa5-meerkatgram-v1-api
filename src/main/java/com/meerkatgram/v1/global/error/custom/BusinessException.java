package com.meerkatgram.v1.global.error.custom;

import com.meerkatgram.v1.global.error.constant.CustomErrorCode;
import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException{
    private final CustomErrorCode customErrorCode;

    // 에러코드와 에러메세지를 담아서 보낼려고 만들어두는것
    public BusinessException(CustomErrorCode customErrorCode, String message){
        super(message);
        this.customErrorCode = customErrorCode;
    }
}

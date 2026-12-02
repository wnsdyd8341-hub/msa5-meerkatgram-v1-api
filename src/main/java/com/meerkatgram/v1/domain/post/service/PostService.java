package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import org.springframework.stereotype.Service;

@Service // 자동으로 인스턴스 생성해서 전달해주는 기능을 함
public class PostService {
    public String getPagination(PostIndexRequestDTO postIndexRequestDTO){
        int page = postIndexRequestDTO.page();
        int limit = postIndexRequestDTO.limit();
        int offset = page*limit;

        return String.format("서비스 : %d ",page);
    }
}

package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // 자동으로 인스턴스 생성해서 전달해주는 기능을 함
@RequiredArgsConstructor
public class PostService {
    private final PostMapper postMapper;

    public PostPaginationResponseDTO getPagination(PostIndexRequestDTO postIndexRequestDTO){
        int page = postIndexRequestDTO.page();
        int limit = postIndexRequestDTO.limit();
        int offset = page*limit;

        List<Post> pagination = postMapper.pagination(offset,limit+1);
        // Po = postMapper.pagination(offset,limit+1);
        boolean hasNext = pagination.size()>limit;

        return PostPaginationResponseDTO.from(hasNext ? pagination.subList(0,limit) : pagination,page,hasNext);
        // subList는 n번부터 n번인덱스 전 까지 리스트를 자르는것  0~5 인덱스까지
    }
}

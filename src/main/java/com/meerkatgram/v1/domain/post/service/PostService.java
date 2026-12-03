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
        boolean hasNext = pagination.size()>limit;

        PostPaginationResponseDTO postPaginationResponseDTO = new PostPaginationResponseDTO(pagination,page,hasNext);


        return postPaginationResponseDTO;
    }
}

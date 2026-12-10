package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.entity.PostWithAuthor;
import com.meerkatgram.v1.domain.post.mapper.LikeMapper;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostDetailResponseDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import com.meerkatgram.v1.global.error.constant.CustomErrorCode;
import com.meerkatgram.v1.global.error.custom.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // 자동으로 인스턴스 생성해서 전달해주는 기능을 함
@RequiredArgsConstructor
public class PostService {
    private final PostMapper postMapper;
    private final LikeMapper likeMapper;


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

    public PostDetailResponseDTO getDetail(Long id){
        // Optinal<T> : 값이 있을 수도 있고 없을 수도 있는 상태를 명시적으로 표현하기위한 클래스
        // Optional<T>.orElseThrow() : -결과가 Null 이면 실행할 처리를 작성하는 메소드
        //                             -결과가 Null이 아니면 Optional을 벗기고 <T> 결과를 반환
        // 게시글 조회
        // 에러가 날 경우 내가 원하는 형태로 메세지를 보내고 싶어서 만들어서 씀
        PostWithAuthor post = postMapper.findWithAuthorById(id).orElseThrow(()
            ->new BusinessException(CustomErrorCode.NOT_FOUND_RESOURCE_ERROR,"이미 삭제된 게시글"));

        // 게시글의 좋아요 개수 조회
        long likeCount = likeMapper.countByPostId(id);

        // TODO: 로그인한 유저가 해당 게시글의 좋아요 여부 획득 처리 구현 필요
        boolean liked = false;

        // TODO: 코멘트 기능 추후에 시간여유 있으면 추가 할 것.
        return PostDetailResponseDTO.from(post,likeCount,liked);
    }
}

package com.meerkatgram.v1.domain.post.response;


import com.meerkatgram.v1.domain.post.entity.Post;

import java.util.List;

public record PostPaginationResponseDTO(
    List<PostListItemResponseDTO> posts,
    int page,
    boolean hasNext
) {
    // 정적 팩토리 메소드 : 인스턴스화 안해도 접근가능
    // 생성자라서 위에 List<PostListItemResponseDTO> posts 에 담아준다

    public static PostPaginationResponseDTO from(List<Post> posts, int page, boolean hasNext){
        return new PostPaginationResponseDTO(
            posts.stream().map(post->PostListItemResponseDTO.from(post)).toList(),page,hasNext);
            // posts.stream().map(PostListItemResponseDTO::from).toList(),page,hasNext);  이 형식을 더 많이쓴다
        // map을 이용해서 Post형태의 객체를 PostListItemResponseDTO 의 형태 (id,image)만 들고있는걸로 바꾼다음 List로 변경하는것
    }

}

package com.meerkatgram.v1.domain.post.mapper;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.entity.PostWithAuthor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface PostMapper {
    // 삭제되지 않은 게시글 목록 조회
    List<Post> pagination(@Param("offset")int offset,@Param("limit")int limit);

    // 삭제되지 않은 게시글(작성자 정보 포함) 조회
    // null을 직접 돌려주지 않게 강제해서, null 체크를 잊지 않도록 도와주는 것
    Optional<PostWithAuthor> findWithAuthorById(@Param("id") Long id);
}

package com.meerkatgram.v1.domain.post.controller;


import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostDetailResponseDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import com.meerkatgram.v1.domain.post.service.PostService;
import com.meerkatgram.v1.global.response.GlobalResponseDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor // 생성자 자동으로 만들어준다는 어노테이션
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService; // @Service로 만들어둬서 이렇게 담아도 인스턴스화를 자동으로 해준다
    // Service를 써서 이 생성자를 안쓰고도 인스턴스화 가능
    // public PostController(PostService postService){
    //     this.postService = postService;
    // }

    @GetMapping()
    public ResponseEntity<GlobalResponseDTO<PostPaginationResponseDTO>> index(@Valid PostIndexRequestDTO postIndexRequestDTO){ // @Min 어노테이션 써서 @Valid를 달아줌
        PostPaginationResponseDTO result = postService.getPagination(postIndexRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(GlobalResponseDTO.success(result));
    }


    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponseDTO<PostDetailResponseDTO>> show(
        @Min(value = 1) @PathVariable Long id

    ){
        postService.getDetail(id);
        PostDetailResponseDTO result = postService.getDetail(id);
        return ResponseEntity.ok(GlobalResponseDTO.success(result));
    }


}

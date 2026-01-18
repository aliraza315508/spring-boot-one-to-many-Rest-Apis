package net.javaguides.user.controller;

import net.javaguides.user.dto.PostDto;
import net.javaguides.user.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class PostController {

    PostService postService ;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/{userId}/posts")
    public ResponseEntity<PostDto> addPost(@PathVariable Long userId ,
                                           @RequestBody PostDto postDto){
        PostDto savedPost = postService.addPost(userId, postDto) ;
        return ResponseEntity.ok(savedPost) ;
    }

    @GetMapping("/{userId}/posts/{id}")
    public ResponseEntity<PostDto> getPostById(
            @PathVariable Long userId,
            @PathVariable("id") Long postId) {

        PostDto postDto = postService.getPostById(userId, postId);
        return ResponseEntity.ok(postDto);
    }


    @GetMapping("/{userId}/posts")
    public ResponseEntity<List<PostDto>> getAllPostsByUserId(
            @PathVariable Long userId) {

        List<PostDto> posts = postService.getAllPostsByUserId(userId);

        return ResponseEntity.ok(posts);
    }

    @PutMapping("/{userId}/posts/{id}")
    public ResponseEntity<PostDto> updatePost(
           @PathVariable Long userId,
           @PathVariable("id") Long postId,
           @RequestBody PostDto postDto) {

        PostDto updatedPost = postService.updatePost(userId, postId, postDto);
        return ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("{userId}/posts/{id}")
    public  ResponseEntity<String> deletePost(@PathVariable  Long userId ,
                                              @PathVariable("id") Long postId){
        postService.deletePost(userId, postId);
        return ResponseEntity.ok("Post deleted") ;
    }

}

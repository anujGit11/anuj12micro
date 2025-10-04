package com.Micro.post.PostMicro.controller;


import com.Micro.post.PostMicro.entity.Post;
import com.Micro.post.PostMicro.payload.PostDto;
import com.Micro.post.PostMicro.service.PostService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/m1/posts")
public class PostController {

    @Autowired
    private PostService postService;


    @PostMapping("/createPost")
    public ResponseEntity<Post> savePost(@RequestBody Post post) {

        Post savedPost = postService.savePost(post);
        return new ResponseEntity<>(savedPost, HttpStatus.CREATED);
    }

    @GetMapping("/{postId}")

    public Post getPostByPostId(@PathVariable String postId) {
        Post post = postService.findByPostId(postId);
        return post;
    }


    //commentBreaker-NAME SHOULD Match with YML file instance
    // fallbackMethod-- THIS WILL Call THE METHOD WHEN THE SERVICE IS DOWN AND WE WILL RETURN A MESSAGE
    @GetMapping("/{postId}/comments")
    @CircuitBreaker(name = "commentBreaker",fallbackMethod = "commentFallback")
    public ResponseEntity<PostDto> getPostWithComments(@PathVariable String postId) {//ADD CIRCUIT BREAKER ON THE METHOD...
                                                                                     // WHERE WE ARE CONNECTING THE MICROSERVICES WITH HELP OF REST TEMPLATE..
        PostDto dto = postService.getPostWithComments(postId);
        return new ResponseEntity<>(dto, HttpStatus.OK);

    }

    // THIS METHOD SHLUD RETURN SAME THINGS AS OF HANDLER METHOD
    // THIS METHOD SHLUD USE SAME METHOD ARGS AS OF HANDLER METHOD
    public  ResponseEntity<PostDto> commentFallback(String postId,Exception ex) { // WHEN COMMENT SERVICE IS DOWN THIS METHOD WILL BE CALLED.
        System.out.println("FALLBACK IS EXECUTED BECAUSE SERVICE IS DOWN:"+ ex.getMessage());
        ex.printStackTrace();

        PostDto postDto = new PostDto();// WE HAVE TO RETURN SAME OBJECT AS OF FALLBACK METHOD..
        postDto.setPostId("1234");
        postDto.setTitle("Server Down");
        postDto.setDescription("Server Down");
        return  new ResponseEntity<>(postDto,HttpStatus.BAD_REQUEST);
    }


}
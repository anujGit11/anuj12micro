package com.Micro.post.PostMicro.service;

import com.Micro.post.PostMicro.config.RestTemplateConfig;
import com.Micro.post.PostMicro.entity.Post;
import com.Micro.post.PostMicro.payload.PostDto;
import com.Micro.post.PostMicro.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private RestTemplateConfig restTemplate;

    public Post savePost(Post post){

        String postId = UUID.randomUUID().toString();
        post.setId(postId);
        Post savedPost = postRepository.save(post);
        return savedPost;
    }

    public Post findByPostId(String postId) {
        Optional<Post> byId = postRepository.findById(postId);
        Post post = byId.get();
        return post;
    }

    public PostDto getPostWithComments(String postId) {

        Optional<Post> byId = postRepository.findById(postId);
        Post post = byId.get();

        ArrayList comments = restTemplate.getRestTemplate().getForObject("http://localhost:8082/api/m1/comments/"+postId, ArrayList.class);


        PostDto dto = new PostDto();
        dto.setPostId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setDescription(post.getDescription());
        dto.setContent(post.getDescription());
        dto.setComments(comments);

        return dto;


    }
}

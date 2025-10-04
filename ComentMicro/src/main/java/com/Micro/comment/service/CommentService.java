package com.Micro.comment.service;

import com.Micro.comment.config.RestTemplateConfig;
import com.Micro.comment.entity.Comment;
import com.Micro.comment.payload.Post;
import com.Micro.comment.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@Service
public class CommentService {


    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private RestTemplateConfig restTemplate;


    public Comment saveComment(Comment comment){

        Post post = restTemplate.getRestTemplate().getForObject("http://localhost:8081/api/m1/posts/"+comment.getPostId(), Post.class);


        if(post!=null){
            String commentId = UUID.randomUUID().toString();
            comment.setCommentId(commentId);
            Comment  savedComment = commentRepository.save(comment);
            return savedComment;
        }else{
            return null;
        }
    }

    public List<Comment> getAllCommentsByPostId(String postId) {

        List<Comment> comments = commentRepository.findByPostId(postId);
        return comments;
    }
}

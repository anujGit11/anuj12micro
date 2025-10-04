package com.Micro.comment.controller;

import com.Micro.comment.entity.Comment;
import com.Micro.comment.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/m1/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping("/saveComment")
    public ResponseEntity<Comment> saveComment(@RequestBody Comment comment){

        Comment com = commentService.saveComment(comment);
        return new ResponseEntity<>(com, HttpStatus.OK);
    }

    @GetMapping("/{postId}")
    public List<Comment> getAllCommentsByPostId(@PathVariable String postId){

        List<Comment> comments = commentService.getAllCommentsByPostId(postId);
        return comments;
    }

}

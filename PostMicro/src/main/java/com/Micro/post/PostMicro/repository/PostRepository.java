package com.Micro.post.PostMicro.repository;

import com.Micro.post.PostMicro.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, String> {
}
package com.example.Quora.service;

import com.example.Quora.entity.Post;
import com.example.Quora.repository.PostRepositroy;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
@Data
@Service
@RequiredArgsConstructor

public class PostService {
    private final PostRepositroy postRepository;

    public List<Post> getAllPost(){
        return postRepository.findAll();
    }
    public Post newPost(Post post){
       return postRepository.save(post);
    }
    public void deletePost(String id){
        postRepository.deleteById(id);
    }
    public Post editPost(Post post){
        return postRepository.save(post);
    }
    public List<Post> getPostById(String id){
        return postRepository.findById(id).stream().toList();
    }

}

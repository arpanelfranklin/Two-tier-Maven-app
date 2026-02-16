package com.example.Quora.controller;

import com.example.Quora.entity.Post;
import com.example.Quora.service.PostService;
import lombok.Generated;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.*;
@Controller
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping("/")
    public String getPost(Model model){
        model.addAttribute("posts",postService.getAllPost());
        return "index";

    }
    @GetMapping("/post/new")
    public String newPost(){
        return "newPost";
    }
    @PostMapping("/post/new")
    public String newPost(Post post){
        postService.newPost(post);
        return "redirect:/";
    }
    @PostMapping("/post/delete/{id}")
    public String deletePost(@PathVariable String id){
        postService.deletePost(id);
        return "redirect:/";
    }
    @GetMapping("/post/edit/{id}")
    public String editPost(@PathVariable String id, Model model){
        Post post = postService.getPostById(id).get(0);
        model.addAttribute("post",post);
        return "editPost";

    }
    @PostMapping("/post/edit/{id}")
    public String updatePost(Post post){
        postService.editPost(post);
        return "redirect:/";
    }

}

// PostController.java
package com.sanika.blogapp.controller;

import com.sanika.blogapp.model.Post;
import com.sanika.blogapp.repository.PostRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PostController {

    private final PostRepository postRepository;

    public PostController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/posts") // keep this one
    public String getAllPosts(Model model) {
        model.addAttribute("posts", postRepository.findAll());
        return "posts"; // Thymeleaf template
    }
}
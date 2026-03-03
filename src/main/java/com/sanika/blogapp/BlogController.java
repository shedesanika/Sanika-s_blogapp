package com.sanika.blogapp;

import com.sanika.blogapp.model.Post;
import com.sanika.blogapp.repository.PostRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class BlogController {

    private final PostRepository postRepository;

    public BlogController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // Home page → displays some posts or welcome
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("posts", postRepository.findAll());
        return "index"; // Thymeleaf template: index.html
    }

    // All Posts page
    @GetMapping("/all-posts")  // Changed from /posts to /all-posts to avoid conflict
    public String allPosts(Model model) {
        model.addAttribute("posts", postRepository.findAll());
        return "posts"; // Thymeleaf template: posts.html
    }

    // Create Post page
    @GetMapping("/create-post") // Changed to avoid conflict
    public String createPostForm(Model model) {
        model.addAttribute("post", new Post());
        return "create"; // Thymeleaf template: create.html
    }

    // Handle form submission
    @PostMapping("/create-post") // Must match GET form URL
    public String createPostSubmit(@ModelAttribute Post post) {
        postRepository.save(post);
        return "redirect:/all-posts"; // Redirect to All Posts after creation
    }
}
package com.sanika.blogapp;

import com.sanika.blogapp.model.Post;
import com.sanika.blogapp.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class BlogController {

    @Autowired
    private PostRepository postRepository;

    // HOME PAGE
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // SHOW ALL BLOGS
    @GetMapping("/blogs")
    public String blogs(Model model) {

        List<Post> posts = postRepository.findAll();

        model.addAttribute("posts", posts);

        return "blogs";
    }

    // CREATE BLOG PAGE
    @GetMapping("/create")
    public String createForm(Model model) {

        model.addAttribute("post", new Post());

        return "create";
    }

    // SAVE BLOG
    @PostMapping("/save")
    public String savePost(@ModelAttribute Post post) {

        post.setPublishDate(LocalDate.now());

        postRepository.save(post);

        return "redirect:/blogs";
    }

    // VIEW SINGLE BLOG
    @GetMapping("/blog/{id}")
    public String viewBlog(@PathVariable Long id, Model model) {

        Post post = postRepository.findById(id).orElse(null);

        model.addAttribute("post", post);

        return "blog-view";
    }

    // SAVED POSTS PAGE
    @GetMapping("/saved")
    public String saved() {
        return "saved";
    }

    // COMMUNITY PAGE
    @GetMapping("/community")
    public String community() {
        return "community";
    }

    // EXPLORE PAGE
    @GetMapping("/explore")
    public String explore() {
        return "explore";
    }

    // LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // SIGNUP PAGE
    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    @GetMapping("/profile")
public String profile() {
    return "profile";
}

@GetMapping("/settings")
public String settings() {
    return "settings";
}
}
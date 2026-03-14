package com.social.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.social.app.repository.PostRepository;
import com.social.app.model.Post;

@Controller
public class PostController {

private final PostRepository repo;

public PostController(PostRepository repo){
this.repo=repo;
}

@GetMapping("/")
public String feed(Model model){
model.addAttribute("posts",repo.findAll());
model.addAttribute("post",new Post());
return "feed";
}

@PostMapping("/post")
public String createPost(@ModelAttribute Post post){

repo.save(post);

return "redirect:/";
}

}

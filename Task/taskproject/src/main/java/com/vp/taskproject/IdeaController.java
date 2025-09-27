package com.vp.taskproject;
import com.vp.taskproject.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class IdeaController {

    @Autowired
    private IdeaRepository ideaRepository;

    // Show homepage with ideas
    @GetMapping("/")
    public String index(Model model) {
        List<Idea> ideas = ideaRepository.findAll();
        Idea mostDiscussed = ideaRepository.findMostDiscussed();

        model.addAttribute("ideas", ideas);
        model.addAttribute("mostDiscussed", mostDiscussed);
        return "index";
    }

    // Show form to create idea
    @GetMapping("/ideas/create")
    public String createIdeaForm() {
        return "createIdea";
    }

    // Handle idea submission
    @PostMapping("/ideas")
    public String createIdea(@RequestParam String title,
                             @RequestParam String description) {
        Idea idea = new Idea();
        idea.setUserId(1); // Hardcoded user id for simplicity
        idea.setTitle(title);
        idea.setDescription(description);
        ideaRepository.save(idea);
        return "redirect:/";
    }

    // Upvote an idea
    @PostMapping("/ideas/{id}/upvote")
    public String upvoteIdea(@PathVariable int id) {
        ideaRepository.upvote(id);
        return "redirect:/";
    }
}

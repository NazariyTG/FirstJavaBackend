package com.Nazariy.store;

import com.Nazariy.store.models.Post;
import com.Nazariy.store.repo.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@Controller
public class HomeController {

    @Autowired
    private PostRepository postRepository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("title", "MainPage");
        Iterable<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
        return "index";

    }

    @GetMapping("/about")
    public String about(Model model) {
        //model.addAttribute("title","MainPage");
        return "about";

    }

    @GetMapping("/newpost")
    public String newpost(Model model) {
        //model.addAttribute("title","MainPage");
        return "newpost";

    }

    @PostMapping("/newpost")
    public String newpostsubmit(@RequestParam String title,@RequestParam String anons, @RequestParam String fullText, Model model) {
        Post post = new Post(title, anons, fullText);
        postRepository.save(post);
        return "newpostsuccesfull";


    }

    @GetMapping("details/{id}")
    public String datailes(@PathVariable(value = "id") long id, Model model){
        if(!postRepository.existsById(id)){
            return "redirect:/";
        }
        Post post = postRepository.findById(id).orElseThrow();
        post.setViews(post.getViews() + 1);
        postRepository.save(post);

        Optional<Post> post2 = postRepository.findById(id);
        ArrayList<Post> res = new ArrayList<>();
        post2.ifPresent(res::add);
        model.addAttribute("post", res);
        return "details";
    }
    @GetMapping("details/{id}/edit")
    public String edit(@PathVariable(value = "id") long id, Model model){
        if(!postRepository.existsById(id)){
            return "redirect:/";
        }
        Optional<Post> post = postRepository.findById(id);
        ArrayList<Post> res = new ArrayList<>();
        post.ifPresent(res::add);
        model.addAttribute("post", res);
        return "edit";
    }
    @PostMapping("details/{id}/edit")
    public String newpostedit(@PathVariable(value = "id") long id ,@RequestParam String title,@RequestParam String anons, @RequestParam String fullText, Model model) {
        Post post = postRepository.findById(id).orElseThrow();
        post.setTitle(title);
        post.setAnons(anons);
        post.setFullText(fullText);

        postRepository.save(post);
        return "newpostsuccesfull";


    }

    @GetMapping("details/{id}/remove")
    public String remove(@PathVariable(value = "id") long id, Model model){
        if(!postRepository.existsById(id)){
            return "redirect:/";
        }
        Post post = postRepository.findById(id).orElseThrow();
        postRepository.delete(post);
        return "redirect:/";
    }

}
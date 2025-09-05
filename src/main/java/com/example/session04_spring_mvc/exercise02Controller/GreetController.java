package com.example.session04_spring_mvc.exercise02Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class GreetController {
    @GetMapping("/greet")
    public String greet(@RequestParam ("name") String name, Model model){
        model.addAttribute("name",name);
        return "greet";

    }

}

package com.example.session04_spring_mvc.exercise01Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {
   @GetMapping
  public String home(){
       return "index";
   }
}

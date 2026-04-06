package com.varun.backEnd.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @GetMapping("/home")
    public String sayWelcome(){
        return "Welcome to your first website Mr. Varun";
    }
}

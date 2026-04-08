package com.varun.backEnd.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @RequestMapping(value = "/home", method = {RequestMethod.GET,RequestMethod.POST})
    public String sayWelcome(){
        return "Welcome to your first website Mr. Varun";
    }
}

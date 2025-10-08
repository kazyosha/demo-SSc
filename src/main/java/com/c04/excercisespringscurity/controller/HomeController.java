package com.c04.excercisespringscurity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = {"/", "/home"})
public class HomeController {

    @RequestMapping()
    public String home() {
        return "home/homepage";
    }


}

package com.portfolio.portfolio_springnboot.portfolio.controller;

import com.portfolio.portfolio_springnboot.portfolio.model.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/portfolio")
public class PortfolioController {

    @GetMapping({"", "/home"})
    public String index(Model model){
        Person person = new Person("Gael", "Garcia", "Software Developer");
        model.addAttribute("person", person);
        return "index";
    }
}

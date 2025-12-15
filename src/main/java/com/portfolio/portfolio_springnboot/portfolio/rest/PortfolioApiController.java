package com.portfolio.portfolio_springnboot.portfolio.rest;

import com.portfolio.portfolio_springnboot.portfolio.model.Person;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Api")
public class PortfolioApiController {

    @GetMapping("portfolio")
    public Person getPerson(){
        return new Person("Gael", "Garcia", "Software Developer");
    }
}

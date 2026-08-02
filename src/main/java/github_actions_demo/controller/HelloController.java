package github_actions_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello GitHub Actions!";
    }

    @GetMapping("/about")
    public String about() {
        return "Learning GitHub Actions with Spring Boot!";
    }

}
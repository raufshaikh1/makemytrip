package com.example.makemytrip;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class train {

    @GetMapping("/Train")
    public String getData() {
        return "The train will be late today";
    }
}
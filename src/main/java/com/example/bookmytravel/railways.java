package com.example.bookmytravel;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class railways {

    @GetMapping("/railways")
    public String getData() {
        return "Hello welcome to BookMyPlan, Please book railways tickets at 10% discount";
    }
}
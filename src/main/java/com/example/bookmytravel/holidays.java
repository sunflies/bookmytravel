package com.example.bookmytravel;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class holidays {

    @GetMapping("/holidays")
    public String getData() {
        return "Hello welcome to BookMyPlan, Please book hotel tickets at 10% discount";
    }
}
package com.rohit.intrusion_detection.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/public")
public class Public {

    @PostMapping("/health_check")
    public ResponseEntity<String> healthCheck(){
        return new ResponseEntity<>("Healthy", HttpStatus.OK);
    }
}

package org.example1.javaproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//annotation represent the bean
public class HelloController {
    @GetMapping("/hello")//it is for only for below method
    public String hello(){
        return "Hello World";
    }

}

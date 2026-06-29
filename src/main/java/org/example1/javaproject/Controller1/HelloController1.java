package org.example1.javaproject.Controller1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController1 {
    @GetMapping("hello1")
    public String hello1(){
        return "Hello,Iam Asha";
    }
}

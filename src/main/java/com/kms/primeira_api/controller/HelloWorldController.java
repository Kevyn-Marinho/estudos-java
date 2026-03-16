package com.kms.primeira_api.controller;


import com.kms.primeira_api.domain.User;
import com.kms.primeira_api.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController {

    @Autowired
    private HelloWorldService helloWorldService;

    @GetMapping
    public String helloWorld(){
        return this.helloWorldService.sayHello("kevyn");
    }

    @PostMapping("/{id}")
    public String postHelloWorld(@PathVariable("id") String id, @RequestBody User user ){
        return this.helloWorldService.sayHello(user.getFirstName() + " " + user.getLastName() + " " + id);
    }
}

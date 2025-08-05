package com.maldsz.SpringStudy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maldsz.SpringStudy.service.HelloWorldService;

@RestController
@RequestMapping("/hello-world") //endpoint
public class HelloWorldControler {
    private HelloWorldService helloWorldService;

    public HelloWorldControler(HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    }

    @GetMapping // identifies the method, in this case is 
    // GET /hello-world
     public String HelloWorld() {
        return helloWorldService.helloWorld("Marco");
     }

     @PostMapping("/{id}")
     public void HelloWorldPost(@PathVariable("id") String id, @RequestBody HelloWorldService hello){
        this.helloWorldService = hello;
     }
}

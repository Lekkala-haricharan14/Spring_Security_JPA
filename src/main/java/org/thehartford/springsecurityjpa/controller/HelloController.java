package org.thehartford.springsecurityjpa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.thehartford.springsecurityjpa.model.MyUser;
import org.thehartford.springsecurityjpa.service.MyUserService;

@RestController
@RequestMapping("/api")
public class HelloController {
    @Autowired
    MyUserService myUserService;
    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello, World! This is a public endpoint.";
    }
    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Hello, Admin! This is a protected endpoint.";
    }
    @GetMapping("/user/hello")
    public String userHello() {
        return "Hello, User! This is a protected endpoint.";
    }
    @PostMapping("/public/register")
    ResponseEntity<MyUser> registerUser(@RequestBody MyUser user)
    {
        return ResponseEntity.status(HttpStatus.OK).body(myUserService.registerUser(user));
    }

}

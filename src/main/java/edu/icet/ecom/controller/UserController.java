package edu.icet.ecom.controller;

import edu.icet.ecom.model.dto.User;
import edu.icet.ecom.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public String testUser() {
        return "test user";
    }

    @PostMapping("/save")
    public User save(@RequestBody User user){
        userService.save(user);
        return user;
    }
}

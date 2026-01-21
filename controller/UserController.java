package com.example.proj1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.proj1.Model.Details;
import com.example.proj1.Model.ServiceCategory;
import com.example.proj1.Model.SubService;
import com.example.proj1.Model.User;
import com.example.proj1.service.DetailsService;
import com.example.proj1.service.UserService;

@RestController
@RequestMapping("/usdb")
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true")
public class UserController {
    @Autowired
    UserService us;
    @Autowired
    DetailsService ds;
    
    @PostMapping("/user")
    ResponseEntity<?> user(@RequestBody User u){
        User res=us.userdashbd(u);
        if (res == null) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Invalid Credentials");
    }
    return ResponseEntity.ok(res); 
    }

     @GetMapping("/categories")
    public ResponseEntity<List<ServiceCategory>> getAllCategories() {
        return ResponseEntity.ok(us.getAllCategories());
    }

    @GetMapping("/subservices/{categoryId}")
    public ResponseEntity<List<SubService>> getSubServices(@PathVariable Long categoryId) {
        return ResponseEntity.ok(us.getSubServicesByCategory(categoryId));
    }

        @GetMapping("/user/{email}")
    public List<Details> getByUser(@PathVariable String email) {
        return ds.getByUserEmail(email);
    }

}

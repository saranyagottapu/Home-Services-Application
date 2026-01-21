package com.example.proj1.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.proj1.Model.Account;
//import com.example.proj1.repository.AccountRepository;
import com.example.proj1.service.AccountService;

@RestController
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AccountService as;

    @PostMapping("/regi")
    ResponseEntity<?> m1(@RequestBody Account a){
        String res=as.userRegister(a);
        if(res=="All inputs need to fill"){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(res);
        }
        else if(res=="Registration Successfull"){
            return ResponseEntity.ok(res);
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).body(res);
    }

    @PostMapping("/log")
public ResponseEntity<?> login(@RequestBody Account a) {
    Account res = as.userLogin(a);
    if (res == null) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Invalid Credentials");
    }
    Map<String, Object> response = new HashMap<>();
    response.put("email", res.getEmail());
    response.put("role", res.getRole()); 

    return ResponseEntity.ok(response);
}


}

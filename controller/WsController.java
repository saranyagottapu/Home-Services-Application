package com.example.proj1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.proj1.service.WsService;

@RestController
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RequestMapping("/api/whatsapp")
public class WsController {

    @Autowired
    private WsService service;

    @PostMapping("/send")
    public String send(@RequestParam String number, @RequestParam String message) {
        return service.sendMessage(number, message);
    }
}

package com.example.proj1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class SmsService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String AUTHKEY = "your_auth_key_here"; // 🔁 Replace with your actual MSG91 AuthKey
    private static final String TEMPLATE_ID = "your_template_id_here"; // 🔁 Replace with MSG91 template ID

    public void sendSms(String mobile, String message) {
        String url = "https://control.msg91.com/api/v5/flow/";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("authkey", AUTHKEY);

        Map<String, Object> body = new HashMap<>();
        body.put("template_id", TEMPLATE_ID);
        body.put("mobiles", mobile); // example: 919123456789
        body.put("VAR1", message); // matches the {{VAR1}} in your MSG91 template

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

        System.out.println("SMS Sent: " + response.getBody());
    }
}

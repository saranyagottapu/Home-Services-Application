package com.example.proj1.service;

import com.example.proj1.Model.Details;
import com.example.proj1.repository.DetailsRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class WsService {

    private final String instanceId = "instance130012"; // ✅ Your actual instance ID
    private final String token = "rg9gsfnr6h6yu2b5";     // ✅ Your actual token

    @Autowired
    private DetailsRepository repo;

    // ✅ Send WhatsApp message
    public String sendMessage(String number, String message) {
        String url = "https://api.ultramsg.com/" + instanceId + "/messages/chat";

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("token", token);
        body.add("to", number); // E.g. +91xxxxxxxxxx
        body.add("body", message);

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        return response.getBody();
    }

    // ✅ Check incoming WhatsApp replies every 10 seconds
    @Scheduled(fixedRate = 10000)
    public void checkRepliesAndUpdateStatus() {
        String url = "https://api.ultramsg.com/" + instanceId + "/messages?token=" + token;
        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<String> res = restTemplate.getForEntity(url, String.class);
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(res.getBody());
            JsonNode messages = root.get("data");

            if (messages != null) {
                for (JsonNode msg : messages) {
                    String body = msg.get("body").asText().trim();
                    System.out.println("📥 Message received: " + body);

                    String[] parts = body.split(" ");
                    if (parts.length != 2 || !parts[1].matches("\\d+")) continue;

                    String command = parts[0].toLowerCase();
                    Long id = Long.parseLong(parts[1]);

                    Optional<Details> opt = repo.findById(id);
                    if (opt.isPresent()) {
                        Details work = opt.get();

                        // Skip if already handled
                        if (command.equals("accept") && work.isAcceptedByWorker()) continue;
                        if (command.equals("reject") && !work.isAcceptedByWorker()) continue;
                        if (command.equals("complete") && work.isCompleted()) continue;

                        switch (command) {
                            case "accept":
                                work.setWorkStatus("Accepted");
                                work.setAcceptedByWorker(true);
                                if (work.getWorker() != null) work.getWorker().setAvailable(false);
                                sendMessage(work.getUserPhone(), "✅ Your work request has been *Accepted* by " + work.getWorkerName());
                                break;

                            case "reject":
                                work.setWorkStatus("Rejected");
                                work.setAcceptedByWorker(false);
                                if (work.getWorker() != null) work.getWorker().setAvailable(true);
                                sendMessage(work.getUserPhone(), "❌ Your work request has been *Rejected* by " + work.getWorkerName());
                                break;

                            case "complete":
                                work.setCompleted(true);
                                work.setWorkStatus("Completed");
                                if (work.getWorker() != null) work.getWorker().setAvailable(true);
                                sendMessage(work.getUserPhone(), "🎉 Your work has been *Completed* by " + work.getWorkerName());
                                break;

                            default:
                                System.out.println("⚠ Unknown command: " + command);
                                break;
                        }

                        repo.save(work);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public String sendOtpToUser(Long workId) {
    Optional<Details> opt = repo.findById(workId);
    if (opt.isPresent()) {
        Details work = opt.get();

        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);
        work.setOtp(otp);
        repo.save(work);

        String message = "🔐 Your OTP to confirm worker arrival is: *" + otp + "*";
        sendMessage(work.getUserPhone(), message); // ✅ Send to user

        return "OTP sent to user successfully.";
    } else {
        return "❌ Work not found.";
    }
}

    
}

package com.example.proj1.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.proj1.Model.Details;
import com.example.proj1.service.DetailsService;

import com.example.proj1.service.WsService;

@RestController
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true")
@RequestMapping("/Mapping")
public class DetailsController {
    @Autowired
    DetailsService ds;

    @Autowired
    WsService ws;

    @PostMapping("/assign")
    public Details assignWork(@RequestBody Details details) {
        return ds.saveDetails(details);
    }

    @GetMapping("/admin/all")
public List<Details> getAllBookings() {
    return ds.getAllBookingsSortedByDate();
}

    @GetMapping("/user/{email}")
    public List<Details> getByUser(@PathVariable String email) {
        return ds.getByUserEmail(email);
    }

    @GetMapping("/worker/{email}")
    public List<Details> getByWorker(@PathVariable String email) {
        return ds.getByWorkerEmail(email);
    }

    @PutMapping("/status/{id}")
    public Details updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ds.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void deleteWork(@PathVariable Long id) {
        ds.deleteById(id);
    
    }
    @PutMapping("/generate-otp/{id}")
public ResponseEntity<String> generateOtp(@PathVariable Long id) {
    String result = ds.generateOtpAndSend(id);
    return ResponseEntity.ok(result);
}

@PostMapping("/verify-otp/{id}")
public ResponseEntity<String> verifyOtp(@PathVariable Long id, @RequestParam String otp) {
    boolean valid = ds.verifyOtp(id, otp);
    if (valid) {
        return ResponseEntity.ok("OTP Verified Successfully!");
    } else {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid OTP");
    }
}

@PutMapping("/worker-arrived/{id}")
public ResponseEntity<String> markWorkerArrived(@PathVariable Long id) {
    Details d = ds.getById(id);
    if (d == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");

    d.setWorkerReached(true);
    ds.saveDetails(d);

    String result = ws.sendOtpToUser(id);

    return ResponseEntity.ok("✅ Worker marked as arrived & " + result);
}



@PutMapping("/complete/{id}")
public ResponseEntity<String> markComplete(@PathVariable Long id) {
    Details d = ds.getById(id);
    if (d == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");
    }

    d.setCompleted(true);
    ds.saveDetails(d);

    return ResponseEntity.ok("✅ Work marked as completed");
}



@PostMapping("/send-otp/{id}")
public ResponseEntity<String> sendOtpToWorker(@PathVariable Long id) {
    return ResponseEntity.ok(ds.generateOtpAndSend(id));
}
@GetMapping("/test/{id}")
public ResponseEntity<?> test(@PathVariable Long id) {
    Details d = ds.getById(id);
    if (d == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");
    return ResponseEntity.ok(d);
}


}

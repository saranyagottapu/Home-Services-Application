package com.example.proj1.controller;

import com.example.proj1.Model.Details;
import com.example.proj1.Model.Worker;
import com.example.proj1.repository.WorkerRepository;
import com.example.proj1.service.DetailsService;
import com.example.proj1.service.WorkerService;
import com.example.proj1.service.WsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//import java.util.stream.Collectors;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RequestMapping("/wkdb")
public class WorkerController {
    @Autowired
    WorkerRepository workerRepo;

    @Autowired
    private WorkerService workerService;

    @Autowired
    private WsService ws;

    @Autowired
    DetailsService ds;


    @PostMapping("/worker")
    public ResponseEntity<?> addWorker(@RequestBody Worker w) {
        Worker saved = workerService.addWorker(w);
        if (saved == null) {
            return ResponseEntity.badRequest().body("User session invalid or account not found");
        }
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/workers")
public List<Worker> getAllWorkers() {
    List<Worker> workers = workerRepo.findAll();
    for (Worker w : workers) {
        if (w.getAccount() != null) {
            w.getAccount().setWorkers(null); // Break the loop
        }
    }
    return workers;
}

    @PutMapping("/update-worker/{id}")
    public Worker updateWorker(@PathVariable Long id, @RequestBody Worker updated) {
        return workerService.updateWorker(id, updated);
    }

    @DeleteMapping("/delete-worker/{id}")
    public ResponseEntity<?> deleteWorker(@PathVariable Long id) {
        workerService.deleteWorker(id);
        return ResponseEntity.ok("Deleted");
    }
    // --- WorkerController.java ---
   @GetMapping("/search/skill")
public List<Worker> searchWorkersBySkill(@RequestParam String skill) {
    return workerService.findAvailableBySkill(skill);
}

   @GetMapping("/details/{id}")
public ResponseEntity<Worker> getWorkerDetails(@PathVariable Long id) {
    Worker worker = workerService.findById(id);
    if (worker != null && worker.getAccount() != null) {
        worker.getAccount().setWorkers(null);
        worker.getAccount().setUsers(null); 
    }

    return worker != null ? ResponseEntity.ok(worker) : ResponseEntity.notFound().build();
}

@PutMapping("/generate-otp/{id}")
public ResponseEntity<String> genferateOtp(@PathVariable Long id) {
        Details d = ds.getById(id);
if (d == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");

    // or use repo directly

    if (d == null) return ResponseEntity.notFound().build();

    String otp = String.valueOf((int)(Math.random() * 9000) + 1000); // 4-digit OTP
    d.setOtp(otp);
    d.setOtpVerified(false);

    ds.saveDetails(d); // or repo.save(d);

    // Send OTP via WhatsApp
    ws.sendMessage(d.getWorkerPhone(), "🔐 Your OTP is: " + otp);

    return ResponseEntity.ok("OTP sent successfully to worker.");
}


}

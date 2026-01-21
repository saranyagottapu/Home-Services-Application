package com.example.proj1.service;

import com.example.proj1.Model.Account;
import com.example.proj1.Model.Worker;
import com.example.proj1.repository.AccountRepository;
import com.example.proj1.repository.WorkerRepository;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkerService {

    @Autowired
    private WorkerRepository workerRepo;

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private HttpSession session;

    // --- Add Worker ---
    public Worker addWorker(Worker w) {
        if ((w.getUsername() == null || w.getUsername().isEmpty()) ||
            (w.getEmail() == null || w.getEmail().isEmpty()) ||
            (w.getLocation() == null || w.getLocation().isEmpty()) ||
            (w.getSkill() == null || w.getSkill().isEmpty())) {
            return null;
        }

        Long id = (Long) session.getAttribute("userid"); 
        if (id == null) return null;

        Account acc = accountRepo.findById(id);
        if (acc == null) return null;

        w.setAccount(acc);

        return workerRepo.save(w);
    }

    // --- Get All Workers ---
    public List<Worker> getAllWorkers() {
        return workerRepo.findAll();
    }

    // --- ✅ Update Worker (Fixed Version) ---
    public Worker updateWorker(Long id, Worker w) {
        Worker wr = workerRepo.findById(id).orElse(null);
        if (wr == null) {
            System.out.println(" Worker not found with ID: " + id);
            return null;
        }

        // Update fields only if not null
        if (w.getUsername() != null) wr.setUsername(w.getUsername());
        if (w.getPhone() != null) wr.setPhone(w.getPhone());
        if (w.getLocation() != null) wr.setLocation(w.getLocation());
        if (w.getSkill() != null) wr.setSkill(w.getSkill());
        if (w.getEmail() != null) wr.setEmail(w.getEmail());
        if (w.getDescription() != null) wr.setDescription(w.getDescription());

        // Always update availability
        wr.setAvailable(w.getAvailable());

        Worker saved = workerRepo.save(wr);
        System.out.println("Worker updated: " + saved.getId());
        return saved;
    }

    // --- Delete Worker ---
    public void deleteWorker(Long id) {
        Worker worker = workerRepo.findById(id).orElse(null);
        if (worker != null) {
            // Detach account to avoid constraint violation
            worker.setAccount(null);
            workerRepo.delete(worker);
        }
    }

    // --- Find by Location + Skill (for /search) ---
    public List<Worker> findAvailableBySkill(String skill) {
    return workerRepo.findBySkillIgnoreCaseAndAvailableTrue(skill);
}


    // --- Get One Worker by ID ---
    public Worker findById(Long id) {
        return workerRepo.findById(id).orElse(null);
    }
}

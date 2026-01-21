package com.example.proj1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.proj1.Model.ServiceCategory;
import com.example.proj1.Model.SubService;
import com.example.proj1.Model.Worker;
import com.example.proj1.service.Adminservice;

//import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AdminController {

    @Autowired
    private Adminservice service;

    @PostMapping("/add-category")
    public ResponseEntity<?> addCategory(@RequestBody ServiceCategory category) {
        System.out.println("Saving category: " + category.getCatname() + " | " + category.getImageUrl());
        ServiceCategory saved = service.addService(category);
        System.out.println("jfdsjvnjnv");
        if (saved == null) {
            return ResponseEntity.badRequest().body("Missing or invalid category data");
        }
        return ResponseEntity.ok(saved);
    }

     @PostMapping("/add-subservice")
    public ResponseEntity<?> addSubService(@RequestBody SubService subService) {
        SubService saved = service.addSubService(subService);
        if (saved == null) {
            return ResponseEntity.badRequest().body("Invalid subcategory or category ID");
        }
        return ResponseEntity.ok(saved);
    }

    // @GetMapping("/categories")
    // public ResponseEntity<List<ServiceCategory>> getAllCategories() {
    //     return ResponseEntity.ok(service.getAllCategories());
    // }

    // @GetMapping("/subservices/{categoryId}")
    // public ResponseEntity<List<SubService>> getSubs(@PathVariable Long categoryId) {
    //     return ResponseEntity.ok(service.getSubServicesByCategory(categoryId));
    // }

    //  Get category by name (useful for subcategory addition by name)
    // @GetMapping("/category-by-name/{name}")
    // public ResponseEntity<ServiceCategory> getCategoryByName(@PathVariable String name) {
    //     ServiceCategory cat = service.getCategoryByName(name);
    //     if (cat == null) {
    //         return ResponseEntity.notFound().build();
    //     }
    //     return ResponseEntity.ok(cat);
    // }

    @PutMapping("/update-category/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Long id, @RequestBody ServiceCategory updatedCat) {
    ServiceCategory updated = service.updateCategory(id, updatedCat);
    if (updated == null) {
        return ResponseEntity.status(404).body("Category not found with ID: " + id);
    }
    return ResponseEntity.ok(updated);
}


    @PutMapping("/update-subservice/{id}")
    public ResponseEntity<?> updateSubService(@PathVariable Long id, @RequestBody SubService updatedSub) {
        return ResponseEntity.ok(service.updateSubService(id, updatedSub));
    }


        @GetMapping("/workers")
    public List<Worker> getAllWorkers() {
        return service.getAllWorkers(); // call service method
    }

    @PutMapping("/update-worker/{id}")
    public Worker updateWorker(@PathVariable Long id, @RequestBody Worker updated) {
        
        return service.updateWorker(id, updated);
    }

    @DeleteMapping("/delete-worker/{id}")
    public ResponseEntity<?> deleteWorker(@PathVariable Long id) {
        service.deleteWorker(id); // call service logic
        return ResponseEntity.ok("Deleted");
    }
}

package com.example.proj1.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.proj1.Model.ServiceCategory;
import com.example.proj1.Model.SubService;
import com.example.proj1.Model.Worker;
import com.example.proj1.repository.ServiceCategoryRepository;
import com.example.proj1.repository.SubserviceRepository;
import com.example.proj1.repository.WorkerRepository;

@Service
public class Adminservice {

    @Autowired
    private ServiceCategoryRepository serviceRepo;

    @Autowired
    private SubserviceRepository subRepo;

    @Autowired
    private WorkerRepository workerRepo;

    public ServiceCategory addService(ServiceCategory sc) {
        if ((sc.getCatname() == null || sc.getCatname().trim().isEmpty())
        || (sc.getImageUrl() == null || sc.getImageUrl().trim().isEmpty())) {
        System.out.println("Saving category: " + sc.getCatname() + " | " + sc.getImageUrl());
        System.out.println("hiii");
    return null;
    }

        ServiceCategory existing = serviceRepo.findByCatname(sc.getCatname());
        if (existing != null) {
            return null;
    }
        System.out.println("hdfbgdkng");
        return serviceRepo.save(sc);
    }

    public SubService addSubService(SubService ss) {
        if (ss.getName() == null || ss.getName().trim().isEmpty()
            || ss.getImageUrl() == null || ss.getImageUrl().trim().isEmpty()
            || ss.getCategory() == null || ss.getCategory().getId() == null) {
            return null;
        }

        Long categoryId = ss.getCategory().getId();
        ServiceCategory category = serviceRepo.findById(categoryId).orElse(null);

        if (category == null) return null;

        List<SubService> existingSubs = subRepo.findByCategoryId(category.getId());
        for (SubService s : existingSubs) {
            if (s.getName().equalsIgnoreCase(ss.getName())) {
                return null;
        }
    }

        ss.setCategory(category);
        return subRepo.save(ss);
    }

    public ServiceCategory updateCategory(Long id, ServiceCategory updatedCat) {
    ServiceCategory existing = serviceRepo.findById(id).orElse(null);
    if (existing != null) {
        System.out.println("Updating category: " + id + " -> " + updatedCat.getCatname());
        existing.setCatname(updatedCat.getCatname());
        existing.setImageUrl(updatedCat.getImageUrl());
        return serviceRepo.save(existing);
    }
    System.out.println("Category not found with ID: " + id);
    return null;
}

    public SubService updateSubService(Long id, SubService updatedSub) {
        SubService existing = subRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(updatedSub.getName());
            existing.setImageUrl(updatedSub.getImageUrl());
            return subRepo.save(existing);
        }
        return null;
    }

   public List<Worker> getAllWorkers() {
    return workerRepo.findAll();
}

public Worker updateWorker(Long id, Worker updated) {
    Worker w = workerRepo.findById(id).orElse(null);
    w.setUsername(updated.getUsername());
    w.setPhone(updated.getPhone());
    w.setLocation(updated.getLocation());
    return workerRepo.save(w);
}

public void deleteWorker(Long id) {
    workerRepo.deleteById(id);
}



}

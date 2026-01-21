package com.example.proj1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.proj1.Model.SubService;
import java.util.List;
@Repository
public interface SubserviceRepository extends JpaRepository<SubService, Long> {
    List<SubService> findByCategoryId(Long categoryId); // For nested view
}

package com.example.proj1.repository;

import java.util.List;

//import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.proj1.Model.Account;
//import com.example.proj1.Model.SubService;
import com.example.proj1.Model.Worker;

@Repository
public interface WorkerRepository extends JpaRepository<Worker,Long>{

    Worker findByEmail(String email);

    Worker findByAccount(Account acc);
    List<Worker> findBySkillIgnoreCaseAndAvailableTrue(String skill);
    List<Worker> findByActiveTrue();

}

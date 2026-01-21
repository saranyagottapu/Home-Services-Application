package com.example.proj1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.proj1.Model.Account;
@Repository
public interface AccountRepository extends JpaRepository<Account,Integer>{

    Account findByEmail(String email);

    Account findByUsername(String username);

    Account findById(Long id);

}

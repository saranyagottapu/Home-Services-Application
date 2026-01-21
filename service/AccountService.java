package com.example.proj1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.proj1.Model.Account;
import com.example.proj1.repository.AccountRepository;

import jakarta.servlet.http.HttpSession;
@Service
public class AccountService {
    @Autowired
    AccountRepository ar;

    @Autowired
    HttpSession session;

    public String userRegister(Account a) {
        if((a.getEmail()==null || a.getEmail().isEmpty())||
            a.getUsername()==null || a.getUsername().isEmpty() ||
            a.getPassword()==null || a.getPassword().isEmpty()||
            a.getRole()==null || a.getRole().isEmpty()){
                return "All inputs need to fill";
            }
        Account exist=ar.findByEmail(a.getEmail());
        if(exist!=null){
            return "Email already Exists";
        }
        Account exist1=ar.findByUsername(a.getUsername());
        if(exist1!=null){
            return "Username already Exists";
        }
        ar.save(a);
        return "Registration Successfull";
    }

    public Account userLogin(Account a) {
    if ((a.getEmail() == null || a.getEmail().isEmpty()) ||
        (a.getPassword() == null || a.getPassword().isEmpty()) ||
        (a.getRole() == null || a.getRole().isEmpty())) {
        return null;
    }
    Account exist = ar.findByEmail(a.getEmail());
    if (exist != null && exist.getPassword().equals(a.getPassword()) && exist.getRole().equals(a.getRole())) {
        session.setAttribute("userid", exist.getId());
        return exist; 
    }
    return null;
}


}

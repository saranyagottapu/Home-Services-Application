package com.example.proj1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.proj1.Model.Account;
import com.example.proj1.Model.ServiceCategory;
import com.example.proj1.Model.SubService;
import com.example.proj1.Model.User;
import com.example.proj1.repository.AccountRepository;
import com.example.proj1.repository.ServiceCategoryRepository;
import com.example.proj1.repository.SubserviceRepository;
import com.example.proj1.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class UserService {

    @Autowired
    UserRepository ur;

    @Autowired
    HttpSession session;

    @Autowired
    AccountRepository ar;

    @Autowired
    ServiceCategoryRepository sr;

    @Autowired
    SubserviceRepository ss;

    public User userdashbd(User u) {
    if ((u.getLocation() == null || u.getLocation().isEmpty()) ||
        (u.getPhone() == null || u.getPhone().isEmpty() )||
        (u.getDateTime() == null)) {
        return null;
    }

    Long id = (Long) session.getAttribute("userid");
    if (id == null) {
        return null;
    }

    Account acc = ar.findById(id.intValue()).orElse(null);
    if (acc == null) {
        return null;
    }

    // User existingUser = ur.findByAccount(acc);// if user already exists in table .... 
    // if (existingUser != null) {   //...it is creating new but it with same account id ..
    //     return existingUser; // ....it showing 500 error .so if ,findByAccount not null then just return exist one but not new one.
    // }

    User existingUser = ur.findByEmail(acc.getEmail());
    // the above only return .but, we need to update the fields of latest.
    if (existingUser != null) {
        // Update fields
        existingUser.setLocation(u.getLocation());
        existingUser.setPhone(u.getPhone());
        existingUser.setDateTime(u.getDateTime());
        return ur.save(existingUser);
    }

    u.setEmail(acc.getEmail());
    u.setAccount(acc);
    u.setUsername(acc.getUsername());

    ur.save(u);
    return u;
}

    public List<ServiceCategory> getAllCategories() {
        return sr.findAll();
    }

    public List<SubService> getSubServicesByCategory(Long id) {
        return ss.findByCategoryId(id);
    }

    public ServiceCategory getCategoryByName(String name) {
        return sr.findByCatname(name);
    }

}

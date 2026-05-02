package com.example.demo.services;

import com.example.demo.dao.AppUserRepository;
import com.example.demo.dao.RoleRepository;
import com.example.demo.entity.AppUser;
import com.example.demo.entity.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl {

    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public ResponseEntity<?> addUser(AppUser userInfo) {
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        Role roleUser = roleRepository.findByName("super_admin");
        userInfo.setRole(roleUser);
        appUserRepository.save(userInfo);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    public AppUser fidUserByUsername(String username) {
        return appUserRepository.findByUsername(username).get();
    }

    public List<AppUser> getUsers() {
        return appUserRepository.findAll();
    }
}
package com.vimukthi.studentsys.service;

import com.vimukthi.studentsys.entity.Admin;
import com.vimukthi.studentsys.repository.AdminRepo;
import com.vimukthi.studentsys.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepo adminRepo;

    private final BCryptPasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    public AdminService(AdminRepo adminRepo, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.adminRepo = adminRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String login(String username, String password) {
        Optional<Admin> adminOpt = adminRepo.findByUsername(username);
        if (adminOpt.isPresent() && passwordEncoder.matches(password, adminOpt.get().getPassword())) {
            return jwtUtil.generateToken(username); // Return the token
        }
        return null;
    }

}

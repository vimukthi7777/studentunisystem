package com.vimukthi.studentsys.util;

import com.vimukthi.studentsys.entity.Admin;
import com.vimukthi.studentsys.repository.AdminRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AdminRepo adminRepo;
    private final BCryptPasswordEncoder passwordEncoder;

    public DataInitializer(AdminRepo adminRepo, BCryptPasswordEncoder passwordEncoder) {
        this.adminRepo = adminRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (adminRepo.findByUsername("Admin").isEmpty()) {
            String hashedPassword = passwordEncoder.encode("admin@123");
            Admin admin = new Admin("Admin", hashedPassword);
            adminRepo.save(admin);
            System.out.println("Admin created!");
        }
    }
}

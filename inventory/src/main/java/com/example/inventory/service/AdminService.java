package com.example.inventory.service;

import com.example.inventory.entity.Admin;
import com.example.inventory.repository.AdminRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService implements UserDetailsService {

    private final AdminRepository adminRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AdminService(AdminRepository adminRepository, BCryptPasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Spring Security login handler
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Admin admin = adminRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Admin not found"));

        return User.builder()
                .username(admin.getEmail())
                .password(admin.getPassword()) // hashed password
                .roles("ADMIN")
                .build();
    }

    // Optional: profile fetch
    public Optional<Admin> getProfile(String email) {
        return adminRepository.findByEmail(email);
    }

    // Optional: change password
    public String changePassword(String email, String oldPassword, String newPassword) {
        Optional<Admin> adminOpt = adminRepository.findByEmail(email);
        if(adminOpt.isEmpty()) return "Admin not found";

        Admin admin = adminOpt.get();
        if(!passwordEncoder.matches(oldPassword, admin.getPassword())) return "Old password incorrect";

        admin.setPassword(passwordEncoder.encode(newPassword));
        adminRepository.save(admin);

        return "Password changed successfully";
    }
}

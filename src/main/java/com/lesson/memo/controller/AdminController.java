package com.lesson.memo.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lesson.memo.model.Admin;
import com.lesson.memo.repository.AdminRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/signup")
    public String showSignupForm() {
        return "admin-signup";
    }

    @PostMapping("/signup")
    public String registerAdmin(
            @RequestParam("lastName") String lastName,
            @RequestParam("firstName") String firstName,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            Model model) {

        if (adminRepository.findByEmail(email).isPresent()) {
            model.addAttribute("errorMessage", "このメールアドレスは既に登録されています。");
            return "admin-signup";
        }

        Admin admin = new Admin();
        admin.setLastName(lastName);
        admin.setFirstName(firstName);
        admin.setEmail(email);
        admin.setPassword(passwordEncoder.encode(password)); // 暗号化して保存

        adminRepository.save(admin);
        return "redirect:/admin/signin?registered";
    }

    @GetMapping("/signin")
    public String showSigninForm() {
        return "admin-signin";
    }
}
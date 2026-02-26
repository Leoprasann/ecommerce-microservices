package com.userService.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    // Accessible to any logged-in user
    @GetMapping("/profile")
    public String profile(Authentication authentication) {
        return "Logged in as: " + authentication.getName();
    }

    // Only ADMIN role can access
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String admin() {
        return "Welcome Admin!";
    }
}

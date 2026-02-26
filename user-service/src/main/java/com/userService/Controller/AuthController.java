package com.userService.Controller;

import com.userService.dto.*;
import com.userService.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(
            @RequestBody RegisterRequest request) {

        String result = userService.register(request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, result, null)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(
            @RequestBody LoginRequest request) {

        String token = userService.login(request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Login successful", token)
        );
    }
}
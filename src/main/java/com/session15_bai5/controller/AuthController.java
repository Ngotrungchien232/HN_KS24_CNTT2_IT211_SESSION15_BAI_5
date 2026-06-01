package com.session15_bai5.controller;

import com.session15_bai5.dto.ApiResponse;
import com.session15_bai5.dto.LoginRequest;
import com.session15_bai5.dto.RegisterRequest;
import com.session15_bai5.store.UserStore;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserStore userStore;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserStore userStore, PasswordEncoder passwordEncoder) {
        this.userStore = userStore;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody RegisterRequest request) {
        if (userStore.existsByUsername(request.getUsername())) {
            return ResponseEntity.status(409)
                    .body(new ApiResponse("Username da ton tai"));
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        userStore.save(request.getUsername(), encodedPassword);

        return ResponseEntity.status(201)
                .body(new ApiResponse("Dang ky thanh cong"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest request) {
        if (!userStore.existsByUsername(request.getUsername())) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse("Sai thong tin dang nhap"));
        }

        String encodedPassword = userStore.getEncodedPassword(request.getUsername());
        boolean isMatch = passwordEncoder.matches(request.getPassword(), encodedPassword);

        if (!isMatch) {
            return ResponseEntity.status(401)
                    .body(new ApiResponse("Sai thong tin dang nhap"));
        }

        return ResponseEntity.status(200)
                .body(new ApiResponse("Dang nhap thanh cong"));
    }
}

package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.service.AuthService;
import com.inventory.smartinventory.dto.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private final AuthService s;

	public AuthController(AuthService s) {
		this.s = s;
	}

	@PostMapping("/register")
	public AuthResponse register(@RequestBody RegisterRequest r) {
		return s.register(r);
	}

	@PostMapping("/login")
	public AuthResponse login(@RequestBody LoginRequest r) {
		return s.login(r);
	}
}

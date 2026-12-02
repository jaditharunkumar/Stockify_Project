package com.inventory.smartinventory.service;

import com.inventory.smartinventory.entity.User;
import com.inventory.smartinventory.repository.UserRepository;
import com.inventory.smartinventory.dto.*;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class AuthService {
	private final UserRepository r;
	private final PasswordEncoder e;

	public AuthService(UserRepository r, PasswordEncoder e) {
		this.r = r;
		this.e = e;
	}

	public AuthResponse register(RegisterRequest x) {
		if (r.findByEmailIgnoreCase(x.email()).isPresent())
			throw new IllegalArgumentException("Email already registered");
		User u = new User();
		u.setName(x.name());
		u.setEmail(x.email());
		u.setPassword(e.encode(x.password()));
		u.setRole("ADMIN");
		u = r.save(u);
		return new AuthResponse("Registered", u.getId(), u.getName(), u.getEmail(), u.getRole());
	}

	public AuthResponse login(LoginRequest x) {
		User u = r.findByEmailIgnoreCase(x.email())
				.orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
		if (!e.matches(x.password(), u.getPassword()))
			throw new IllegalArgumentException("Invalid credentials");
		return new AuthResponse("Login successful", u.getId(), u.getName(), u.getEmail(), u.getRole());
	}
}

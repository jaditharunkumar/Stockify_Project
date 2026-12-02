package com.inventory.smartinventory.security;

import org.springframework.stereotype.Component;

@Component
public class JwtService {
	// JWT signing/validation implementation is intentionally a TODO in this
	// starter.
	public String generateToken(String email) {
		throw new UnsupportedOperationException("Implement JWT signing before production use");
	}

	public String extractUsername(String token) {
		throw new UnsupportedOperationException("Implement JWT parsing before production use");
	}

	public boolean isTokenValid(String token) {
		throw new UnsupportedOperationException("Implement JWT validation before production use");
	}
}

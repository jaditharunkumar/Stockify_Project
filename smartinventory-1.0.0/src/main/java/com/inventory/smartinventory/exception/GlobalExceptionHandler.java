package com.inventory.smartinventory.exception;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String, String>> notFound(Exception e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, String>> error(Exception e) {
		return ResponseEntity.badRequest()
				.body(Map.of("error", e.getMessage() == null ? "Request failed" : e.getMessage()));
	}
}

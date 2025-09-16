package com.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login.entity.login;
import com.login.service.LoginService;

@RestController
@RequestMapping("/api/users")
public class LoginController {
	
  @Autowired
  private LoginService loginService;
  
  // Cadastro
  @PostMapping("/register")
  public ResponseEntity<?> registerUser(@RequestBody login login){
	  if (login.getUsername() == null || login.getPassword() == null) {
		  return ResponseEntity.badRequest().body("Username ou senha ausentes");
	}
	  try {
		  login createdUser = loginService.createUser(login);
		  return ResponseEntity.ok(createdUser);
	  } catch (RuntimeException e) {
		  return ResponseEntity.badRequest().body(e.getMessage());
	  }
  }


 // Login
@PostMapping("/login")
public ResponseEntity<String> loginUser(@RequestBody login login){
	if (login.getUsername() == null || login.getPassword() == null) {
		return ResponseEntity.badRequest().body("Username ou senha ausente");
	}
	
	return loginService.login(login.getUsername(), login.getPassword())
			.map(user -> ResponseEntity.ok("Login realizado com sucesso!"))
			.orElse(ResponseEntity.status(401).body("Usuário ou senha incorretos"));
}
}

package com.login.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.login.entity.login;

public interface LoginRepository extends JpaRepository<login, Long> {
	
	//Buscar usuário pelo username e password
	Optional<login> findByUsernameAndPassword(String username, String password);
	
	//Verificar se já existe username
	Optional<login> findByUsername(String username);
	

}

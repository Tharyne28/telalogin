package com.login.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.login.entity.login;
import com.login.repository.LoginRepository;

@Service
public class LoginService {

	private final LoginRepository loginRepository;
	
	public LoginService(LoginRepository loginRepository) {
	this.loginRepository = loginRepository;
	}
	
	public List<login> getAllUsers() {
		return loginRepository.findAll();
	}
	
	public login getUserById(Long id) {
		return loginRepository.findById(id).orElse(null);
	
	}

        //Cadastro de usuário
        public login createUser (login loginEntity) {
          //checar se o username já existecontrolePet1Application
        if (loginRepository.findByUsername(loginEntity.getUsername()).isPresent()) {
        	throw new RuntimeException("Username já existe");
        }
        return loginRepository.save(loginEntity);
        }
        
       // Login
        public Optional<login> login(String username, String password){
        	return loginRepository.findByUsernameAndPassword(username, password);
         }
        
        public void deleteUser(Long id) {
        	loginRepository.deleteById(id);
        }
        
    }
        
        
        
        
        
        
        
        
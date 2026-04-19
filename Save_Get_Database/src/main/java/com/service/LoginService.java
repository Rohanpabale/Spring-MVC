package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Login;
import com.repository.LoginRepository;

@Service
public class LoginService {
@Autowired
LoginRepository loginRepository;

public void saveData(Login login) {
	this.loginRepository.saveData(login);
}

public List<Login> getAllData(){
	List<Login> list= this.loginRepository.getAllData();
	return list;
}
}

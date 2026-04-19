package com.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.entity.Login;

@Repository
public class LoginRepository {
@Autowired
HibernateTemplate hibernateTemplate;

public HibernateTemplate getHibernateTemplate() {
	return hibernateTemplate;
}


public LoginRepository(HibernateTemplate hibernateTemplate) {
	super();
	this.hibernateTemplate = hibernateTemplate;
}


public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
	this.hibernateTemplate = hibernateTemplate;
}


//-----------------------------------------------
//save 
@Transactional
public void saveData(Login login) {
	this.hibernateTemplate.save(login);
}

//getAllData
public List<Login> getAllData(){
	List<Login> list=this.hibernateTemplate.loadAll(Login.class);
	return list;
}
}

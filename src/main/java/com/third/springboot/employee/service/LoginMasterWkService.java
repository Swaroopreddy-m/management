package com.third.springboot.employee.service;

import com.third.springboot.employee.entity.LoginMasterWk;
import java.util.List;

public interface LoginMasterWkService {

	// Fetch all users
	List<LoginMasterWk> getAllUsers();

	// Fetch a user by login ID
	LoginMasterWk getUserById(Long Id);

	// Fetch a user by system user ID
	LoginMasterWk getUserBySystemUserId(String systemUserId);
	
	// Fetch a user by login user ID
	LoginMasterWk getUserByLoginUserId(String LoginUserId);

}
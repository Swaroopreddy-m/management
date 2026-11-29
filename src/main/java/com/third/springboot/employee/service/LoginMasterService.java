package com.third.springboot.employee.service;

import com.third.springboot.employee.entity.LoginMaster;
import java.util.List;

public interface LoginMasterService {

	// Fetch all users
	List<LoginMaster> getAllUsers();

	// Fetch a user by login ID
	LoginMaster getUserByLoginId(Long Id);

	// Fetch a user by system user ID
	LoginMaster getUserBySystemUserId(String systemUserId);
	
	// Fetch a user by login user ID
	LoginMaster getUserByLoginUserId(String LoginUserId);
}
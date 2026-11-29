package com.third.springboot.employee.service;

import com.third.springboot.employee.entity.UserMaster;
import com.third.springboot.employee.entity.LoginMaster;
import com.third.springboot.employee.repository.UserMasterRepository;
import com.third.springboot.employee.repository.LoginMasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserMasterServiceImpl implements UserMasterService {

	@Autowired
	private UserMasterRepository userMasterRepository;

	@Override
	public List<UserMaster> getAllUsers() {
		return userMasterRepository.findAll();
	}

	@Override
	public UserMaster getUserByCustomerId(String customerId) {
		return userMasterRepository.findByCustomerId(customerId);
	}

	@Override
	public UserMaster getUserBySystemUserId(String systemUserId) {
		return userMasterRepository.findBySystemUserId(systemUserId);
	}

}
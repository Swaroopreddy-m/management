package com.third.springboot.employee.service;

import com.third.springboot.employee.entity.LoginMasterWk;
import com.third.springboot.employee.repository.LoginMasterWkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginMasterWkServiceImpl implements LoginMasterWkService {

	@Autowired
	private LoginMasterWkRepository loginMasterWkRepository;

	@Override
	public List<LoginMasterWk> getAllUsers() {
		return loginMasterWkRepository.findAll();
	}

	@Override
	public LoginMasterWk getUserById(Long uniqueid) {
		return loginMasterWkRepository.findById(uniqueid).orElse(null);
	}

	@Override
	public LoginMasterWk getUserBySystemUserId(String systemuserid) {
		return loginMasterWkRepository.findBySystemUserId(systemuserid);
	}

	@Override
	public LoginMasterWk getUserByLoginUserId(String loginuserid) {
		return loginMasterWkRepository.findByLoginUserId(loginuserid);
	}
	
}
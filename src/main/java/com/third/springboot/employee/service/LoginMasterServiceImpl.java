package com.third.springboot.employee.service;

import com.third.springboot.employee.entity.LoginMaster;
import com.third.springboot.employee.repository.LoginMasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginMasterServiceImpl implements LoginMasterService {

	@Autowired
	private LoginMasterRepository loginMasterRepository;

	@Override
	public List<LoginMaster> getAllUsers() {
		return loginMasterRepository.findAll();
	}

	@Override
	public LoginMaster getUserByLoginId(Long uniqueid) {
		return loginMasterRepository.findById(uniqueid).orElse(null);
	}
	

	@Override
	public LoginMaster getUserBySystemUserId(String loginuserid) {
		return loginMasterRepository.findByLoginUserId(loginuserid);
	}

	@Override
	public LoginMaster getUserByLoginUserId(String loginuserid) {
		return loginMasterRepository.findByLoginUserId(loginuserid);
	}
	
}
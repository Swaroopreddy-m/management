package com.third.springboot.employee.controller;

import com.third.springboot.employee.entity.UserMaster;
import com.third.springboot.employee.entity.LoginMaster;
import com.third.springboot.employee.service.LoginMasterService;
import com.third.springboot.employee.service.UserMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

	@Autowired
	private UserMasterService userMasterService;

	@Autowired
	private LoginMasterService loginMasterService;

	@GetMapping("/")
	public List<UserMaster> getAllUsers() {
		return userMasterService.getAllUsers();
	}

	@GetMapping("/{customerid}")
	public UserMaster getUser(@PathVariable String customerid) {
		return userMasterService.getUserByCustomerId(customerid);
	}

	@PostMapping("/{loginuserid}")
	public LoginMaster getLoginUserSecure(@PathVariable String loginUserId) {
		return loginMasterService.getUserByLoginUserId(loginUserId);
	}

	@GetMapping("/login/{loginuserid}")
	public LoginMaster getLoginUser(@PathVariable String loginUserId) {
		return loginMasterService.getUserByLoginUserId(loginUserId);
	}

}
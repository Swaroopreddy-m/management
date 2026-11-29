package com.third.springboot.employee.service;

import com.third.springboot.employee.entity.UserMaster;
import com.third.springboot.employee.entity.LoginMaster;

import java.util.List;

public interface UserMasterService {

    // Fetch all users
    List<UserMaster> getAllUsers();

    // Fetch a user by customer ID
    UserMaster getUserByCustomerId(String customerId);

    // Fetch a user by system user ID
    UserMaster getUserBySystemUserId(String systemUserId);
}
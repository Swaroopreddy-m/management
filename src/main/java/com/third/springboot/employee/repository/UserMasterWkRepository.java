package com.third.springboot.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.third.springboot.employee.entity.UserMasterWk;

@Repository
public interface UserMasterWkRepository extends JpaRepository<UserMasterWk, String> {

	// Optional: find by systemUserId
	UserMasterWk findBySystemUserId(String systemUserId);

	// Optional: find by userName
	UserMasterWk findByUserName(String userName);
}
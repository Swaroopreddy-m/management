package com.third.springboot.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.third.springboot.employee.entity.LoginMaster;
import com.third.springboot.employee.entity.LoginMasterWk;
import com.third.springboot.employee.entity.UserMaster;

import java.util.List;

@Repository
public interface LoginMasterWkRepository extends JpaRepository<LoginMasterWk, Long> {
	LoginMasterWk findByLoginUserId(String loginuserid);

	LoginMasterWk findBySystemUserId(String systemuserid);
}
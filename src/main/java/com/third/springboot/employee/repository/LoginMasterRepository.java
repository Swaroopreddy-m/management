package com.third.springboot.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.third.springboot.employee.entity.LoginMaster;
import com.third.springboot.employee.entity.LoginMasterWk;

import java.util.List;

@Repository
public interface LoginMasterRepository extends JpaRepository<LoginMaster, Long> {

	LoginMaster findByLoginUserId(String loginuserid);

	LoginMaster findBySystemUserId(String systemuserid);
}
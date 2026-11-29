
package com.third.springboot.employee.config;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import com.third.springboot.employee.entity.UserMaster;
import com.third.springboot.employee.repository.UserMasterRepository;

@Configuration
public class InitialDataConfig {

    @Bean
    CommandLineRunner initializeSuperAdmin(
            UserMasterRepository userMasterRepository) {

        return args -> createInitialSuperAdmin(userMasterRepository);
    }

    @Transactional
    public void createInitialSuperAdmin(
            UserMasterRepository userMasterRepository) {

        String customerId = "SUPERADMIN";

        // Check whether initial Super Admin already exists
        if (userMasterRepository.existsById(customerId)) {
            System.out.println("Initial Super Admin already exists.");
            return;
        }

        UserMaster user = new UserMaster();

        user.setCustomerId(customerId);
        user.setName("Super Admin");
        user.setEmail("swaroop.m@gmail.com");
        user.setMobile("");
        user.setSystemUserId("SUPERADMIN");
        user.setUserName("superadmin");
        user.setUserGroups("SUPERADMIN");
        user.setUserEntity("SUPERADMIN");
        user.setUserStatus("ACTIVE");
        user.setUserType("SA");

        user.setUserLastLoginTime(null);

        user.setCreatedBy("SYSTEM");
        user.setCreatedTime(LocalDateTime.now().toString());

        user.setApprovedBy("SYSTEM");
        user.setApprovedTime(LocalDateTime.now().toString());

        user.setIp("127.0.0.1");
        user.setOthers(null);

        userMasterRepository.save(user);

        System.out.println("Initial Super Admin created successfully.");
    }
}

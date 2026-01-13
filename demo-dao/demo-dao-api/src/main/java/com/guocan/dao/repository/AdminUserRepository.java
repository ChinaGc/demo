package com.guocan.dao.repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.stereotype.Repository;

import com.guocan.dao.entity.admin.AdminUser;



@Repository
public interface AdminUserRepository extends JpaRepositoryImplementation<AdminUser, Long>{

	AdminUser findByLoginName(String loginName);
    
}

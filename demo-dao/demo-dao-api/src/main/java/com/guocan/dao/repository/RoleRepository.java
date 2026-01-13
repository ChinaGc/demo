package com.guocan.dao.repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.stereotype.Repository;

import com.guocan.dao.entity.admin.Role;



@Repository
public interface RoleRepository extends JpaRepositoryImplementation<Role, Long>{

	Role findByName(String name);
}

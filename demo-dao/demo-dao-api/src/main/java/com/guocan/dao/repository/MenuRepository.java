package com.guocan.dao.repository;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.stereotype.Repository;

import com.guocan.dao.entity.admin.Menu;


@Repository
public interface MenuRepository extends JpaRepositoryImplementation<Menu, Long>{

	
}

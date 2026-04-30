package com.mobile.traxxamsapi.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.mobile.traxxamsapi.entity.Role_management_Entity;

/**
 * @author Aswin
 *
 */

public interface Role_management_repo extends CrudRepository<Role_management_Entity,Integer> {
	
	@Query("SELECT t FROM Role_management_Entity t WHERE LOWER(t.user_type) = LOWER(:user_type) ")
	Role_management_Entity findrole(@Param("user_type") String user_type);

}

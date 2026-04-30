/**
 * 
 */
package com.mobile.traxxamsapi.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.mobile.traxxamsapi.entity.LoginEntity;





/**
 * @author Aswin
 *
 */
public interface LoginRepository extends CrudRepository<LoginEntity, Integer> {
	@Query("SELECT t FROM LoginEntity t WHERE LOWER(t.login_name) = LOWER(:login_name) and t.password=:password")
	LoginEntity findUser(@Param("login_name") String login_name, @Param("password") String password);
}

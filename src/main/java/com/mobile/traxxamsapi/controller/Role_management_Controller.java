package com.mobile.traxxamsapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.traxxamsapi.entity.Role_management_Entity;
import com.mobile.traxxamsapi.repository.Role_management_repo;


/**
 * @author Aswin
 *
 */

@RestController
@RequestMapping(value="/role")
public class Role_management_Controller {

	@Autowired
	private Role_management_repo role_management_repo;
	@PostMapping(value="/find")
	public Role_management_Entity findrole(String user_type){
		return  role_management_repo.findrole(user_type);
		
	}
	
}

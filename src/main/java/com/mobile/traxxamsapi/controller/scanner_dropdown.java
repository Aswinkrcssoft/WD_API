package com.mobile.traxxamsapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.traxxamsapi.entity.Scanner_dropdown_Entity;
import com.mobile.traxxamsapi.repository.Scaner_drop_down_repo;
import net.minidev.json.JSONObject;

/**
 * @author Aswin
 *
 */
@RestController
@RequestMapping(value="/audit_details")
public class scanner_dropdown {
	@Autowired
	private Scaner_drop_down_repo scaner_drop_down_repo;
	
	@PostMapping(value="/findropdown")
	public List<Scanner_dropdown_Entity>  find_dropdown(String loc_id,String emp_id) {
		return scaner_drop_down_repo.find_dropdown(loc_id,emp_id);
	}
	
	@PostMapping(value="/findropdownall")
	public List<Scanner_dropdown_Entity>  find_dropdownall() {
		return scaner_drop_down_repo.find_dropdownall();
	}
	
	@PostMapping(value="/findropdowndetails")
	public List<Scanner_dropdown_Entity>  find_dropdowndetails(String audit_id) {
		return scaner_drop_down_repo.find_dropdowndetails(audit_id);
	}
	
	@PostMapping(value="/dropdowncount")
	public JSONObject  find_dropdowncount(String loc_id,String emp_id) {
		
		String count = Long.toString(scaner_drop_down_repo.find_dropdowncount(loc_id,emp_id));

		JSONObject jsonObj = new JSONObject();
		jsonObj.appendField("id", count);
		return jsonObj;
	}
	
	@PostMapping(value="/dropdowncountall")
	public JSONObject  find_dropdowncountall() {
		
		String count = Long.toString(scaner_drop_down_repo.find_dropdowncountall());
		JSONObject jsonObj = new JSONObject();
		jsonObj.appendField("id", count);
		return jsonObj;
	}
	
	

}

/**
 * 
 */
package com.mobile.traxxamsapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.traxxamsapi.entity.MobileScanningEntity;
import com.mobile.traxxamsapi.repository.MobileScanningRepository;

/**
 * @author Aswin
 *
 */

@RestController
@RequestMapping(value="/audit")
public class MobileScanningController {
	@Autowired
	private MobileScanningRepository mobileScanningRepository;
	
	@PostMapping(value="/auditDetails")
	public List<MobileScanningEntity> getAll(){
		return (List<MobileScanningEntity>) mobileScanningRepository.findAll();
	}
	
	@PostMapping(value="/findFac")
	public MobileScanningEntity findFac(String audit_id) {
		
		return mobileScanningRepository.findFacility(audit_id);
	}
	
}

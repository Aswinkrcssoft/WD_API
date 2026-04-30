/**
 * 
 */
package com.mobile.traxxamsapi.controller;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mobile.traxxamsapi.entity.MobileScanningDetailsEntity;
import com.mobile.traxxamsapi.service.MobileScanningDetailsService;

/**
 * @author Aswin
 *
 */

@RestController
@RequestMapping(value="/audit")
public class MobileScanningDetailsController {
	@Autowired
	private MobileScanningDetailsService mobileScanningDetailsService;
	
	@PostMapping(value="/findAll")
	public List<MobileScanningDetailsEntity> getExistingRecords(){
		return mobileScanningDetailsService.getExistingRecords();
	}
	
	//Insert Scanned Details 
	@PostMapping(value="/auditAsset")
	public void auditAsset(@RequestBody MobileScanningDetailsEntity mobileScanningDetailsEntity) {
		mobileScanningDetailsService.addAsset(mobileScanningDetailsEntity);
	}
	
}

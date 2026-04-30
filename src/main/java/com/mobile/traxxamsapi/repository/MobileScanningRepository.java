/**
 * 
 */
package com.mobile.traxxamsapi.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.mobile.traxxamsapi.entity.MobileScanningEntity;

/**
 * @author Aswin
 *
 */
public interface MobileScanningRepository extends CrudRepository<MobileScanningEntity, Integer>{
	@Query(value="SELECT   * from mobile_scanning m WHERE  id=(:audit_id)  order by m.id desc",nativeQuery=true)
	MobileScanningEntity findFacility(@Param("audit_id") String audit_id);
	
}

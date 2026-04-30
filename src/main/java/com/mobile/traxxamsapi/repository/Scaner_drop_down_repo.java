package com.mobile.traxxamsapi.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;


import com.mobile.traxxamsapi.entity.Scanner_dropdown_Entity;
import java.util.List;

/**
 * @author Aswin
 *
 */

public interface Scaner_drop_down_repo extends CrudRepository<Scanner_dropdown_Entity,Integer> {
	
	@Query(value="SELECT  id,audit_name,lm.loc_name,sb.subloc_name,fm.facility_name,fl.cubicle_name from mobile_scanning m left outer join location_master lm on lm.loc_id=m.loc_id left outer join sublocation_master sb on sb.subloc_id=m.subloc_id left outer join facility_master fm on fm.facility_id=m.facility_id left outer join cubicle_master fl on fl.cubicle_id=m.cubicle_id where  closed_by=0  and m.loc_id=:loc_id or m.auditor=:emp_id order by m.id desc",nativeQuery=true)
	
	List<Scanner_dropdown_Entity> find_dropdown(@Param("loc_id") String loc_id,@Param("emp_id") String emp_id );
	
@Query(value="SELECT  id,audit_name,lm.loc_name,sb.subloc_name,fm.facility_name,fl.cubicle_name from mobile_scanning m left outer join location_master lm on lm.loc_id=m.loc_id left outer join sublocation_master sb on sb.subloc_id=m.subloc_id left outer join facility_master fm on fm.facility_id=m.facility_id left outer join cubicle_master fl on fl.cubicle_id=m.cubicle_id where  closed_by=0  order by m.id desc",nativeQuery=true)
	
	List<Scanner_dropdown_Entity> find_dropdownall();
	
	
@Query(value="SELECT  id,audit_name,lm.loc_name,sb.subloc_name,fm.facility_name,fl.cubicle_name from mobile_scanning m left outer join location_master lm on lm.loc_id=m.loc_id left outer join sublocation_master sb on sb.subloc_id=m.subloc_id left outer join facility_master fm on fm.facility_id=m.facility_id left outer join cubicle_master fl on fl.cubicle_id=m.cubicle_id where  closed_by=0 and id=:audit_id  order by m.id desc",nativeQuery=true)
	
	List<Scanner_dropdown_Entity> find_dropdowndetails(@Param("audit_id") String audit_id);


@Query(value="SELECT  count(*) from mobile_scanning  where  closed_by=0 and loc_id=:loc_id  or auditor=:emp_id ",nativeQuery=true)

long find_dropdowncount(@Param("loc_id") String loc_id,@Param("emp_id") String emp_id);

@Query(value="SELECT  count(*) from mobile_scanning  where closed_by=0  ",nativeQuery=true)
long find_dropdowncountall();

}
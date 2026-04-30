package com.mobile.traxxamsapi.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author Aswin
 *
 */
@Entity
@Table(name="mobile_scanning")
public class Scanner_dropdown_Entity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String audit_name;
	private String loc_name;
	private String subloc_name;
	private String facility_name;
	private String cubicle_name;
	
	public String getSubloc_name() {
		return subloc_name;
	}
	public void setSubloc_name(String subloc_name) {
		this.subloc_name = subloc_name;
	}
	public String getFacility_name() {
		return facility_name;
	}
	public void setFacility_name(String facility_name) {
		this.facility_name = facility_name;
	}
	public String getCubicle_name() {
		return cubicle_name;
	}
	public void setCubicle_name(String cubicle_name) {
		this.cubicle_name = cubicle_name;
	}
	public String getLoc_name() {
		return loc_name;
	}
	public void setLoc_name(String loc_name) {
		this.loc_name = loc_name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAudit_name() {
		return audit_name;
	}
	public void setAudit_name(String audit_name) {
		this.audit_name = audit_name;
	}
	
	
	
}

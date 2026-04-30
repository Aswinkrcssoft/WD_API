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
@Table(name="role_management_app")
public class Role_management_Entity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String user_type;
	private String create_pr;
	private String pr_approve;
	private String approve_po;
	private String configure_audit;
	private String audit_report;
	private String approve_grn;
	private String approve_srn;
	public String getUser_type() {
		return user_type;
	}
	public void setUser_type(String user_type) {
		this.user_type = user_type;
	}
	public String getCreate_pr() {
		return create_pr;
	}
	public void setCreate_pr(String create_pr) {
		this.create_pr = create_pr;
	}
	public String getPr_approve() {
		return pr_approve;
	}
	public void setPr_approve(String pr_approve) {
		this.pr_approve = pr_approve;
	}
	public String getApprove_po() {
		return approve_po;
	}
	public void setApprove_po(String approve_po) {
		this.approve_po = approve_po;
	}
	public String getConfigure_audit() {
		return configure_audit;
	}
	public void setConfigure_audit(String configure_audit) {
		this.configure_audit = configure_audit;
	}
	public String getAudit_report() {
		return audit_report;
	}
	public void setAudit_report(String audit_report) {
		this.audit_report = audit_report;
	}
	public String getApprove_grn() {
		return approve_grn;
	}
	public void setApprove_grn(String approve_grn) {
		this.approve_grn = approve_grn;
	}
	public String getApprove_srn() {
		return approve_srn;
	}
	public void setApprove_srn(String approve_srn) {
		this.approve_srn = approve_srn;
	}
	
	
	
	
	

}

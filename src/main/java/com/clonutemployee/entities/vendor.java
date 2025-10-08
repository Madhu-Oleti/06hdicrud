package com.clonutemployee.entities;

import lombok.Getter;
import lombok.Setter;

public class vendor {

	@Setter
	@Getter
	private String id;
	@Setter
	@Getter
	private String firstName;
	@Setter
	@Getter
	private String lastName;
	@Setter
	@Getter
	private String companyName;
	@Setter
	@Getter
	private String webSite;
	@Setter
	@Getter
	private String email;
	@Setter
	@Getter
	private String vstatus;
	@Setter
	@Getter
	private String gstNumber;
	
	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getWebSite() {
		return webSite;
	}

	public void setWebSite(String webSite) {
		this.webSite = webSite;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getVstatus() {
		return vstatus;
	}

	public void setVstatus(String vstatus) {
		this.vstatus = vstatus;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}

	public vendor(String id, String firstName, String lastName, String companyName, String webSite, String email,
			String vstatus, String gstNumber) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.companyName = companyName;
		this.webSite = webSite;
		this.email = email;
		this.vstatus = vstatus;
		this.gstNumber = gstNumber;
	}

	public vendor() {

	}
}
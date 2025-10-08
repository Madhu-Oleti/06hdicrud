package com.clonutemployee.businesslogic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.clonutemployee.entities.vendor;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class vendorOperation {

	public Connection conn;
	public Statement stmt;
	public ResultSet rs;
	String url;
	String user;
	String password;

	@PostConstruct
	public void startConnection() {
		this.url = "";
		this.user = "";
		this.password = "";

		String vcap_service = System.getenv("VCAP_SERVICES");
		System.out.println(vcap_service);
		if (vcap_service != null && vcap_service.length() > 0) {
			try {
				ObjectMapper mapper = new ObjectMapper();
				JsonNode root = mapper.readTree(vcap_service);
				JsonNode serviceRoot = root.path("hanatrial").path(0).path("credentials");

				this.url = serviceRoot.path("url").asText();
				this.user = serviceRoot.path("user").asText();
				this.password = serviceRoot.path("password").asText();

				conn = DriverManager.getConnection(this.url, this.user, this.password);
				stmt = conn.createStatement();
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("Error in VCAP_SERVICE or DB connection Failed");
			}
		}
	}

	public List<vendor> getAllVendors() {
		List<vendor> vendorList = new ArrayList<>();

		try {
			rs = stmt.executeQuery("SELECT top 100 * from VENDOR");

			while (rs.next()) {
				vendorList.add(new vendor(rs.getString("ID"), rs.getString("FIRSTNAME"), rs.getString("LASTNAME"),
						rs.getString("COMPANYNAME"), rs.getString("WEBSITE"), rs.getString("EMAIL"),
						rs.getString("VSTATUS"), rs.getString("GSTNUMBER")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return vendorList;
	}

	public vendor createVendor(vendor payload) throws SQLException {
		String lv_query = "INSERT INTO VENDOR (id,firstname, lastname) VALUES('" + payload.getId() + "','"
				+ payload.getFirstName() + "','" + payload.getLastName() + "')";
		// PreparedStatement prpStmt = conn.prepareStatement(lv_query);
		int row = stmt.executeUpdate(lv_query);
		/*
		 * prpStmt.setString(1, payload.getId()); prpStmt.setString(2,
		 * payload.getFirstName()); prpStmt.setString(3, payload.getLastName());
		 * prpStmt.setString(4, payload.getCompanyName()); prpStmt.setString(5,
		 * payload.getWebsite()); prpStmt.setString(6, payload.getEmail());
		 * prpStmt.setString(7, payload.getGSTNumber());
		 * 
		 * int row = prpStmt.executeUpdate();
		 */

		return payload;
	}

	public vendor getSingleVendor(String id) throws SQLException {

		vendor vendorObj = new vendor();
		rs = stmt.executeQuery("SELECT * from VENDOR  where id =" + id);

		while (rs.next()) {

			vendorObj.setId(rs.getString("FIRSTNAME"));
			vendorObj.setFirstName(rs.getString("FIRSTNAME"));
			vendorObj.setLastName(rs.getString("LASTNAME"));
			vendorObj.setEmail(rs.getString("EMAIL"));
			vendorObj.setCompanyName(rs.getString("COMPANYNAME"));
			vendorObj.setGstNumber(rs.getString("GSTNUMBER"));
		}
		return vendorObj;
	}

	@PreDestroy
	public void endConnection() throws SQLException {
		if (rs != null)
			rs.close();
		if (stmt != null)
			stmt.close();
		if (conn != null)
			conn.close();
	}
}
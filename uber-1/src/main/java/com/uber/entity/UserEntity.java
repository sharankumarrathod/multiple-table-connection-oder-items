package com.uber.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

@RedisHash("User")
//@Table(
//	    name = "paginatio",
//	    uniqueConstraints = {
//	        @UniqueConstraint(columnNames = {"userFirstName", "userLastName"})
//	    }
//	)

public class UserEntity {
	
	
	//@GeneratedValue(strategy = GenerationType.IDENTITY )
	
	@Id
	
	private String usrId;
	private String userFirstName;
	
	private String userLastName;
	
	
	
	private String address;



	public String getUsrId() {
		return usrId;
	}



	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}



	public String getUserFirstName() {
		return userFirstName;
	}



	public void setUserFirstName(String userFirstName) {
		this.userFirstName = userFirstName;
	}



	public String getUserLastName() {
		return userLastName;
	}



	public void setUserLastName(String userLastName) {
		this.userLastName = userLastName;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}
	
	

}

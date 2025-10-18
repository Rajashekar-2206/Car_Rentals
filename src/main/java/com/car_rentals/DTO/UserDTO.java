package com.car_rentals.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {

	private int userID;
	private String userName;
	private String userEmail;
	private long mobileNo;
	
	public UserDTO() {}
	public UserDTO(int userID, String userName, String userEmail, long mobileNo) {
		this.userID = userID;
		this.userName = userName;
		this.userEmail = userEmail;
		this.mobileNo = mobileNo;
	}
	public int getUserID() {
		return userID;
	}
	public void setUserID(int userID) {
		this.userID = userID;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
	@Override
	public String toString() {
		return "UserDTO [userID=" + userID + ", userName=" + userName + ", userEmail=" + userEmail + ", mobileNo="
				+ mobileNo + "]";
	}
	
		
	
}

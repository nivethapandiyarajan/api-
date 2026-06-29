package com.pojo;

/**
 * @Description Used to maintain the add user address output pojo response body
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class AddUserAddress_Output_Pojo {
	
	/**
	 * @Description Used to maintain the add user address output pojo private variables
	 */

	private int status;

	private String message;

	private int address_id;
	
	/**
	 * @Description Used to maintain the add user address output pojo getters and setters methods
	 * @return int
	 * @return String
	 */

	public int getStatus() {
		return status;
	}

	public String getMessage() {
		return message;
	}

	public int getAddress_id() {
		return address_id;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public void setAddress_id(int address_id) {
		this.address_id = address_id;
	}

}

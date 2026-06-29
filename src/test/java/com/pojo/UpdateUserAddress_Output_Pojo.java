package com.pojo;

/**
 * @Description Used to maintain the update user address output pojo response
 *              body
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class UpdateUserAddress_Output_Pojo {

	/**
	 * @Description Used to maintain the update user address output pojo private
	 *              variables
	 */

	private int status;
	private String message;

	/**
	 * @Description Used to maintain the update user address output pojo getters and
	 *              setters methods
	 * @return int
	 * @return String
	 */

	public int getStatus() {
		return status;
	}

	public String getMessage() {
		return message;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}

package com.global;

/**
 * @Description Used to maintain the global datas
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class GlobalDatas {
	
	/**
	 * @Description Used to maintain the global data private variables
	 */
	
	private int statuscode;
	
	private String logtoken;
	
	/**
	 * @Description Used to maintain the global data getters and setters methods
	 * @return int
	 * @return String
	 */

	public int getStatuscode() {
		return statuscode;
	}

	public String getLogtoken() {
		return logtoken;
	}

	public void setStatuscode(int statuscode) {
		this.statuscode = statuscode;
	}

	public void setLogtoken(String logtoken) {
		this.logtoken = logtoken;
	}

}

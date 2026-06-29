package com.pojo;

import java.util.ArrayList;

/**
 * @Description Used to maintain the get user address output pojo response body
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class GetUserAddresses_Output_Pojo {
	
	/**
	 * @Description Used to maintain the get user address output pojo private variables
	 */
	
    private int status;
    private String message;
    private ArrayList<Datum> data;
    
    /**
     * @Description Used to maintain the get user address output pojo getters and setters methods
     * @return int
     * @return String
     * @return ArrayList<Datum>
     * 
     */
    
	public int getStatus() {
		return status;
	}
	public String getMessage() {
		return message;
	}
	public ArrayList<Datum> getData() {
		return data;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public void setData(ArrayList<Datum> data) {
		this.data = data;
	}
    
    

}

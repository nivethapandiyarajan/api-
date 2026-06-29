package com.pojo;

/**
 * @Description Used to maintain the change profile pic output pojo response body
 * @author Vinoth Kumar
 * @Date 27-sept-2022
 */

public class ChangeProfilePic_Output_Pojo {
	
	/**
	 * @Description Used to maintain the change profile pic output pojo private variables
	 */
	
    private int status;
    private String message;
    private DataPic data;
    private int cart_count;
    
    /**
     * @Description Used to maintain the change profile pic output pojo getters and setters methods
     * @return
     */
    
	public int getStatus() {
		return status;
	}
	public String getMessage() {
		return message;
	}
	public DataPic getData() {
		return data;
	}
	public int getCart_count() {
		return cart_count;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public void setData(DataPic data) {
		this.data = data;
	}
	public void setCart_count(int cart_count) {
		this.cart_count = cart_count;
	}
    
    

}

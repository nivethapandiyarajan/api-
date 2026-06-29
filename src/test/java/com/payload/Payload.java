package com.payload;

import com.pojo.AddUserAddress_Input_Pojo;
import com.pojo.DeleteAddress_Input_Pojo;
import com.pojo.SearchProduct_Input_Pojo;
import com.pojo.UpdateUserAddress_Input_Pojo;

/**
 * @Description Used to maintain the payload methods to pass all inputs
 * @author Vinoth Kumar
 * @Date 26-sept-2022
 */

public class Payload {

	/**
	 * 
	 * @Description Used to create add user address payload by passing all argumnets
	 * @param first_name
	 * @param last_name
	 * @param mobile
	 * @param apartment
	 * @param state
	 * @param city
	 * @param country
	 * @param zipcode
	 * @param address
	 * @param address_type
	 * @return AddUserAddress_Input_Pojo
	 */

	public static AddUserAddress_Input_Pojo addUserAddress(String first_name, String last_name, String mobile,
			String apartment, int state, int city, int country, String zipcode, String address, String address_type) {

		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(first_name, last_name,
				mobile, apartment, state, city, country, zipcode, address, address_type);

		return addUserAddress_Input_Pojo;
	}

	/**
	 * 
	 * @Description Used to create update user address payload by passing all
	 *              argumnets
	 * @param address_id
	 * @param first_name
	 * @param last_name
	 * @param mobile
	 * @param apartment
	 * @param state
	 * @param city
	 * @param country
	 * @param zipcode
	 * @param address
	 * @param address_type
	 * @return UpdateUserAddress_Input_Pojo
	 */

	public static UpdateUserAddress_Input_Pojo updateUserAddress(String address_id, String first_name, String last_name,
			String mobile, String apartment, int state, int city, int country, String zipcode, String address,
			String address_type) {

		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(address_id,
				first_name, last_name, mobile, apartment, state, city, country, zipcode, address, address_type);

		return updateUserAddress_Input_Pojo;

	}

	/**
	 * @Description Used to create delete user address payload by passing all
	 *              argumnets
	 * @param address_id
	 * @return DeleteAddress_Input_Pojo
	 */

	public static DeleteAddress_Input_Pojo deleteUserAddress(String address_id) {

		DeleteAddress_Input_Pojo deleteAddress_Input_Pojo = new DeleteAddress_Input_Pojo(address_id);

		return deleteAddress_Input_Pojo;
	}

	/**
	 * @Description Used to create search product payload by passing all arguments
	 * @param product
	 * @return SearchProduct_Input_Pojo
	 */
	
	public static SearchProduct_Input_Pojo searchProduct(String product) {

		SearchProduct_Input_Pojo searchProduct_Input_Pojo = new SearchProduct_Input_Pojo(product);
		
		return searchProduct_Input_Pojo;

	}

}

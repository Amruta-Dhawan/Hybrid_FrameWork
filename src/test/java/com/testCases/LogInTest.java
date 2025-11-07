package com.testCases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.utilities.BaseClass;

public class LogInTest extends BaseClass {

	@Test(dataProvider = "TData")
	void testLogin(String username, String password, String isvalid)
	{
		lp.email(username);
		lp.password(password);
		lp.remember();
		lp.logIn();
	}
	
	@DataProvider(name="TData")
	public String[][] setData()
	{
		String[][] data= {{"iranna@gmail.com","Iranna@123","1"},
				{"abc@gmail.com","abc@123","2"},
				{"pqr@gmail.com","Iranna@123","3"},
				{"iranna@gmail.com","abc@123","4"},
				{"",""},};
		
		return data;
	}
}

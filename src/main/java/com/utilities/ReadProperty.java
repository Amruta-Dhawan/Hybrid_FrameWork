package com.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadProperty {

	
	
	public static String readProperties(String key) throws Exception
	{
		FileInputStream file = new FileInputStream(
				"C:\\Users\\JBK\\Desktop\\Batch270\\Hybrid_FrameWork\\src\\main\\resources\\Confiq.properties");

		Properties pro = new Properties();
		pro.load(file);
        return  pro.getProperty(key);
	}
}

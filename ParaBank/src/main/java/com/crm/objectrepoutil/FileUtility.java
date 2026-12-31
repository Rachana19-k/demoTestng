package com.crm.objectrepoutil;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {

	public String readingDataFromPropertyFile(String key) throws Exception {
		// TODO Auto-generated method stub
				FileInputStream fis = new FileInputStream("./ConfigAppData/ParaBankCredentials.Properties");
				Properties pobj = new Properties();
				pobj.load(fis);
				String data=pobj.getProperty(key);
				return data;
	
	}

}

package Utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import ConstantsData.ConstantsData;

public class FetchDataFromProperty {
	
	public static Properties getDataFromProperty() throws IOException{  //if i want to call data from properties file i will use this utility
		
		FileReader reader= new FileReader(ConstantsData.Prop_File_Path);
		Properties prop= new Properties();
		prop.load(reader);
		return prop;
		
		
		
		
	}

}

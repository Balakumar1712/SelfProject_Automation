package Util;

import org.testng.annotations.DataProvider;

public class DataUtils {
	
	@DataProvider(name = "Data", indices = {1, 2}, parallel = true)
	public String[][] getData() {
		
		String[][] data = new String[3][2];
		data[0][0] = "Test";
		data[0][1] = "Qwerty";
		
		data[1][0] = "Test1";	
		data[1][1] = "Qwerty";
		
		data[2][0] = "Test2";	
		data[2][1] = "Qwerty";
				
		return data;
	}

}

package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	//DataProvider
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path = ".\\testData\\Opencart_LoginData.xlsx";  //Taking xl file from testData
		
		ExcelUtility xlutil = new ExcelUtility(path); //Creating an object for ZLUtility
	
		int totalrows = xlutil.getRowCount("Sheet1");
		int totalcols = xlutil.getCellCount("Sheet1",1);
	
		String logindata[][] = new String[totalrows][totalcols]; //created for two dimension array which can stored
	
		for(int i=1; i<totalrows; i++) // Read the data form xl storing the Data in Row
		{
			for(int j=0; j<totalcols; j++) // i is rows j is col
			{
				logindata[i-1][j] = xlutil.getCellData("Sheet1", i, j);
			}
		}
		
	return logindata; // returning two dimension array
	}
	
	
	//DataProvider 2
	
	//DataProvider3
	
	
	
	
}
